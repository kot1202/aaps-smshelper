package diy.apps.smshelper.compose.console

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import diy.apps.smshelper.compose.devices.RemoteDeviceCard
import diy.apps.smshelper.compose.devices.mathProgress
import diy.apps.smshelper.domain.RemoteDevice
import diy.apps.smshelper.repositories.entites.RemoteDeviceEntity
import diy.apps.smshelper.ui.theme.AppTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

/**
 *
 * 命令控制台界面，包含命令的UI交互。
 * */
@Composable
fun ConsoleScreen(
    deviceId: Int,
    commandId: String,
    onBack: () -> Unit,
    viewModel: ConsoleViewModel = hiltViewModel<ConsoleViewModel, ConsoleViewModel.Factory>(
        creationCallback = { factory ->
            factory.create(deviceId, commandId)
        }
    )
) {
    val device = viewModel.device.collectAsState()
    ConsoleContent(
        device = device.value,
        onSendSmsForCommand = { viewModel.sendSmsForCommand() },
        onBack = onBack
    )
}

// ==================================== Content ===============================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ConsoleContent(
    device: RemoteDevice?,
    onSendSmsForCommand: () -> Unit,
    onBack: () -> Unit,
) {
    var commonProgress by remember { mutableFloatStateOf(mathProgress()) }
    LaunchedEffect("common_progress") {
        while (true) {
            val current = mathProgress()
            commonProgress = current
            delay(100.milliseconds)
        }
    }

    val showBgPicker = remember { mutableStateOf(false) }
    val showBolusPicker = remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "命令控制台") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "退出命令列表"
                        )
                    }
                },
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

            // 设备信息
            if (null != device) {
                // 展示设备信息
                RemoteDeviceCard(
                    remoteDevice = device,
                    progress = commonProgress,
                    onClickCard = { },
                    onLongClickCard = { }
                )
            } else {
                // 未有设备信息
            }

            // 命令参数里包含血糖，则展示触发血糖选择器的按钮
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                onClick = { showBgPicker.value = true }
            ) {
                Text(text = "选择血糖")
            }

            // 命令参数里包含胰岛素，则展示触发胰岛素选择器的按钮
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                onClick = { showBolusPicker.value = true }
            ) {
                Text(text = "选择胰岛素")
            }

            // 生成预览短信


            // 发送短信
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                onClick = onSendSmsForCommand
            ) {
                Text(text = "发送")
            }
        }
    }


    if (showBgPicker.value) {
        //TODO 展示血糖选择器
    }

    if (showBolusPicker.value) {
        //TODO 展示胰岛素选择器
    }
}

@Composable
@Preview(
    showBackground = true,
    widthDp = 393,
    heightDp = 851,
)
private fun PreviewConsoleContent() {
    AppTheme() {
        ConsoleContent(
            device = RemoteDevice(RemoteDeviceEntity(0, "name", "phone", "pin", "code")),
            onSendSmsForCommand = {},
            onBack = {}
        )
    }
}