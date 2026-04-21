package t.apps.aapssmshelper.ui.widget

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

/**
 * 实心圆进度
 *
 * @param modifier 修饰符
 * @param backgroundColor 背景色
 * @param progressColor 进度颜色
 * @param progress 进度
 * */
@Composable
fun CircularSolidProgress(
    modifier: Modifier = Modifier,
    backgroundColor: Color = MaterialTheme.colorScheme.primaryContainer,
    progressColor: Color = MaterialTheme.colorScheme.primary,
    progress: Float = 0.03f
) {
    Canvas(
        modifier = modifier
            .defaultMinSize(24.dp, 24.dp),
        contentDescription = "实心圆进度"
    ) {
        drawCircle(color = backgroundColor)
        drawArc(
            color = progressColor,
            startAngle = -90f,
            sweepAngle = progress * 360f,
            useCenter = true
        )
    }
}

@Composable
@Preview
fun CircularSolidProgressPreview() {
    CircularSolidProgress()
}