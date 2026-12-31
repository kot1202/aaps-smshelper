package diy.apps.smshelper.ui.widget

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Surface
import androidx.compose.ui.Alignment
import diy.apps.smshelper.ui.preview.ComponentPreview
import diy.apps.smshelper.ui.theme.AppTheme
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import diy.apps.smshelper.R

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
        contentDescription = stringResource(R.string.circular_progress)
    ) {
        drawCircle(
            color = backgroundColor,
            radius = size.minDimension / 2 - 1.0f
        )
        drawArc(
            color = progressColor,
            startAngle = -90f,
            sweepAngle = progress * 360f,
            useCenter = true
        )
    }
}

@Composable
@ComponentPreview
private fun CircularSolidProgressPreview() {
    AppTheme {
        Surface {
            Box(Modifier.padding(Space.page), contentAlignment = Alignment.Center) {
                CircularSolidProgress(Modifier.size(Space.counter), progress = 0.75f)
            }
        }
    }
}
