package org.ies.tecnobyte.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Yellow,
    onPrimary = Black,
    secondary = Yellow,
    onSecondary = Black,
    tertiary = BitWhite,
    background = Black,
    onBackground = BitWhite,
    surface = Black,
    onSurface = BitWhite,
    onSurfaceVariant = BitWhite,
    surfaceContainerHighest = Graphite // fondo de los TextField
)

private val LightColorScheme = lightColorScheme(
    primary = Black,
    onPrimary = Color.White,
    secondary = Yellow,
    onSecondary = Black,
    tertiary = DarkYellow,
    background = LightBackground,
    onBackground = Black,
    surface = LightBackground,
    onSurface = Black,
    onSurfaceVariant = TextGrey,
    surfaceContainerHighest = BitWhite // fondo de los TextField
)

@Composable
fun TecnoByteTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // false para que se usen siempre los colores del logo
    // (si es true, en Android 12+ coge los colores del fondo de pantalla)
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}