package diy.apps.smshelper.compose.qr

import android.Manifest
import android.media.AudioManager
import android.media.ToneGenerator
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.mlkit.vision.MlKitAnalyzer
import androidx.camera.view.CameraController
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.accompanist.permissions.shouldShowRationale
import com.google.mlkit.vision.barcode.BarcodeScanner
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import diy.apps.smshelper.R
import diy.apps.smshelper.ui.theme.cameraForeground
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * 展示二维码扫描界面，并负责申请相机权限。
 */
@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun QrScannerScreen(
    onBack: () -> Unit = {},
    onFinish: (String) -> Unit = {}
) {
    val cameraPermissionState = rememberPermissionState(Manifest.permission.CAMERA)

    LaunchedEffect(Unit) {
        if (!cameraPermissionState.status.isGranted) {
            cameraPermissionState.launchPermissionRequest()
        }
    }

    QrScannerContent(
        hasCameraPermission = cameraPermissionState.status.isGranted,
        shouldShowRationale = cameraPermissionState.status.shouldShowRationale,
        onRequestPermission = cameraPermissionState::launchPermissionRequest,
        onBack = onBack,
        onFinish = onFinish
    )
}

/**
 * 根据相机权限状态展示扫描预览或授权说明。
 */
@Composable
internal fun QrScannerContent(
    hasCameraPermission: Boolean,
    shouldShowRationale: Boolean,
    onRequestPermission: () -> Unit,
    onBack: () -> Unit,
    onFinish: (String) -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {
        if (hasCameraPermission) {
            QrCameraPreview(onFinish = onFinish)
        } else {
            CameraPermissionContent(
                shouldShowRationale = shouldShowRationale,
                onRequestPermission = onRequestPermission
            )
        }

        CloseButton(
            onClick = onBack,
            modifier = Modifier.align(Alignment.TopStart)
        )
    }
}

/**
 * 绑定 CameraX 预览和 ML Kit 二维码分析器。
 */
@Composable
private fun QrCameraPreview(onFinish: (String) -> Unit) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val mainExecutor = remember(context) { ContextCompat.getMainExecutor(context) }
    val coroutineScope = rememberCoroutineScope()
    val currentOnFinish by rememberUpdatedState(onFinish)
    val barcodeScanner = remember { createBarcodeScanner() }
    val toneGenerator = remember {
        ToneGenerator(AudioManager.STREAM_NOTIFICATION, ToneGenerator.MAX_VOLUME)
    }
    val cameraController = remember(context) {
        LifecycleCameraController(context).apply {
            cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA
            setEnabledUseCases(CameraController.IMAGE_ANALYSIS)
        }
    }
    var scanCompleted by remember { mutableStateOf(false) }
    var hasFlashUnit by remember { mutableStateOf(false) }
    var torchEnabled by remember { mutableStateOf(false) }
    var cameraError by remember { mutableStateOf(false) }

    DisposableEffect(barcodeScanner) {
        onDispose {
            barcodeScanner.close()
        }
    }

    DisposableEffect(toneGenerator) {
        onDispose {
            toneGenerator.release()
        }
    }

    DisposableEffect(lifecycleOwner, cameraController, barcodeScanner) {
        cameraController.setImageAnalysisAnalyzer(
            mainExecutor,
            MlKitAnalyzer(
                listOf(barcodeScanner),
                ImageAnalysis.COORDINATE_SYSTEM_VIEW_REFERENCED,
                mainExecutor
            ) { result ->
                if (!scanCompleted) {
                    result?.getValue(barcodeScanner)
                        ?.firstOrNull()
                        ?.rawValue
                        ?.takeIf(String::isNotBlank)
                        ?.let { value ->
                            scanCompleted = true
                            cameraController.clearImageAnalysisAnalyzer()
                            toneGenerator.startTone(ToneGenerator.TONE_PROP_BEEP, 150)
                            coroutineScope.launch {
                                delay(1_000)
                                currentOnFinish(value)
                            }
                        }
                }
            }
        )

        try {
            cameraController.bindToLifecycle(lifecycleOwner)
            hasFlashUnit = cameraController.cameraInfo?.hasFlashUnit() == true
        } catch (_: Exception) {
            cameraError = true
        }

        onDispose {
            cameraController.clearImageAnalysisAnalyzer()
            cameraController.unbind()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            factory = { viewContext ->
                PreviewView(viewContext).apply {
                    scaleType = PreviewView.ScaleType.FILL_CENTER
                    implementationMode = PreviewView.ImplementationMode.COMPATIBLE
                    controller = cameraController
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        ScannerControls(hasFlashUnit, torchEnabled) {
            torchEnabled = !torchEnabled
            cameraController.enableTorch(torchEnabled)
        }

        if (cameraError) {
            Text(
                text = stringResource(R.string.qr_scanner_camera_error),
                color = cameraForeground,
                modifier = Modifier
                    .align(Alignment.Center)
                    .background(MaterialTheme.colorScheme.scrim.copy(alpha = 0.7f))
                    .padding(16.dp)
            )
        }
    }
}

@Composable
internal fun androidx.compose.foundation.layout.BoxScope.ScannerControls(
    hasFlashUnit: Boolean, torchEnabled: Boolean, toggleTorch: () -> Unit
) {
    QrScanOverlay()

    if (hasFlashUnit) {
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 96.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.scrim.copy(alpha = 0.55f)
        ) {
            TextButton(onClick = toggleTorch) {
                Icon(
                    painter = painterResource(R.drawable.ic_flashlight),
                    contentDescription = stringResource(
                        if (torchEnabled) {
                            R.string.qr_scanner_disable_torch
                        } else {
                            R.string.qr_scanner_enable_torch
                        }
                    ),
                    tint = cameraForeground
                )
                Text(stringResource(if (torchEnabled) R.string.qr_scanner_disable_torch else R.string.qr_scanner_enable_torch),
                    Modifier.padding(horizontal = 8.dp), color = cameraForeground)
            }
        }
    }
}

/**
 * 展示位于安全区域左上角的返回按钮。
 */
@Composable
internal fun CloseButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .statusBarsPadding()
            .padding(16.dp),
        shape = CircleShape,
        color = MaterialTheme.colorScheme.scrim.copy(alpha = 0.55f)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onClick) {
                Icon(
                    painter = painterResource(R.drawable.ic_back),
                    contentDescription = stringResource(R.string.qr_scanner_close),
                    tint = cameraForeground
                )
            }
            Text(stringResource(R.string.scan_title), Modifier.padding(end = 16.dp), color = cameraForeground)
        }
    }
}

/**
 * 创建只识别二维码格式的 ML Kit 扫描器。
 */
private fun createBarcodeScanner(): BarcodeScanner {
    val options = BarcodeScannerOptions.Builder()
        .setBarcodeFormats(Barcode.FORMAT_QR_CODE)
        .build()
    return BarcodeScanning.getClient(options)
}

/**
 * 绘制扫码区域遮罩、四角标识和操作提示。
 */
@Composable
private fun QrScanOverlay() {
    val maskColor = MaterialTheme.colorScheme.scrim.copy(alpha = 0.55f)
    val cornerColor = MaterialTheme.colorScheme.let { if (it.background.luminance() < 0.5f) it.primary else it.primaryContainer }
    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val frameSize = size.minDimension * 0.68f
            val frameLeft = (size.width - frameSize) / 2f
            val frameTop = (size.height - frameSize) / 2f
            val frameRight = frameLeft + frameSize
            val frameBottom = frameTop + frameSize

            val cornerLength = 36.dp.toPx()
            val cornerWidth = 4.dp.toPx()

            drawRect(maskColor, size = Size(size.width, frameTop))
            drawRect(
                maskColor,
                topLeft = Offset(0f, frameTop),
                size = Size(frameLeft, frameSize)
            )
            drawRect(
                maskColor,
                topLeft = Offset(frameRight, frameTop),
                size = Size(size.width - frameRight, frameSize)
            )
            drawRect(
                maskColor,
                topLeft = Offset(0f, frameBottom),
                size = Size(size.width, size.height - frameBottom)
            )

            drawScanCorner(frameLeft, frameTop, cornerLength, cornerWidth, cornerColor, true, true)
            drawScanCorner(frameRight, frameTop, cornerLength, cornerWidth, cornerColor, false, true)
            drawScanCorner(frameLeft, frameBottom, cornerLength, cornerWidth, cornerColor, true, false)
            drawScanCorner(frameRight, frameBottom, cornerLength, cornerWidth, cornerColor, false, false)
        }

        Text(
            text = stringResource(R.string.qr_scanner_guide),
            color = cameraForeground,
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 48.dp)
        )
    }
}

/**
 * 绘制扫码框的单个直角标识。
 */
private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawScanCorner(
    x: Float,
    y: Float,
    length: Float,
    width: Float,
    color: Color,
    extendsRight: Boolean,
    extendsDown: Boolean
) {
    val horizontalEnd = if (extendsRight) x + length else x - length
    val verticalEnd = if (extendsDown) y + length else y - length
    drawLine(color, Offset(x, y), Offset(horizontalEnd, y), width, StrokeCap.Square)
    drawLine(color, Offset(x, y), Offset(x, verticalEnd), width, StrokeCap.Square)
}

/**
 * 展示相机权限用途并提供重新授权入口。
 */
@Composable
private fun CameraPermissionContent(
    shouldShowRationale: Boolean,
    onRequestPermission: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(
                if (shouldShowRationale) {
                    R.string.qr_scanner_permission_rationale
                } else {
                    R.string.qr_scanner_permission_required
                }
            ),
            style = MaterialTheme.typography.bodyLarge
        )
        Button(
            onClick = onRequestPermission,
            modifier = Modifier.padding(top = 24.dp)
        ) {
            Text(text = stringResource(R.string.qr_scanner_request_permission))
        }
    }
}
