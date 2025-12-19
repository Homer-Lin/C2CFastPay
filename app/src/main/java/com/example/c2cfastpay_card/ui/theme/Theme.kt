package com.example.c2cfastpay_card.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color

// --- 為 Sale 定義的配色方案 ---
val SaleColorScheme = lightColorScheme(
    primary = Color(0xFFE7F2F2),
    onPrimary = Color(0xFF487F81),
    secondary = Color(0xFF759E9F),
    onSecondary = Color.White,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color(0xFFE7F2F2),
    onSurface = Color(0xFF487F81),
)

// --- 為 Wish 定義的配色方案 ---
val WishColorScheme = lightColorScheme(
    primary = Color(0xFFFBE1BF),
    onPrimary = Color(0xFFF79329),
    secondary = Color(0xFFFFC881),
    onSecondary = Color.White,
    background = Color.White,
    onBackground = Color.Black,
    surface = Color(0xFFFBE1BF),
    onSurface = Color(0xFFF79329),
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF759E9F),
    secondary = Color(0xFFFFC881),
    background = Color(0xFF1C1B1F),
    surface = Color(0xFF2C2B2F),
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onBackground = Color.White,
    onSurface = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF759E9F),
    secondary = Color(0xFFFF9800),
    background = Color.White,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onBackground = Color.Black,
    onSurface = Color.Black
)


@Composable
fun C2CFastPay_CardTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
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