package id.antasari.p4appnavigation_230104040085.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = PinkSecondary,
    onPrimary = Color.White,
    secondary = PinkTertiary,
    tertiary = PinkPrimary,
    background = Color(0xFFFFF0F5),
    surface = Color.White,
    onSurface = Color(0xFF212121)
)

@Composable
fun PinkNavioTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = MaterialTheme.typography,
        content = content
    )
}
