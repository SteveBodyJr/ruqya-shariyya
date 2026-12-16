package com.digitalbeavertz.ruqya.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.digitalbeavertz.ruqya.R
import com.digitalbeavertz.ruqya.data.ArabicFont
import com.digitalbeavertz.ruqya.data.ThemeMode

// Fresh green on white: green header and buttons, soft grey circles, two-tone icons, Inter.
// Flat colours only: no gradients, no emoji.

@Immutable
data class RColors(
    val canvas: Color,
    val card: Color,
    val soft: Color,     // chips, tracks, quiet fills
    val ink: Color,      // headings and main text
    val muted: Color,    // secondary text
    val line: Color,
    val green: Color,    // the brand colour: buttons, switches, the selected tab
    val onGreen: Color,
    val header: Color,   // the green header; white text on it
    val deep: Color,     // the dark cards on Home; white text on it
    val link: Color,     // small green text on white (a little deeper, so it reads)
    val greenSoft: Color, // tinted fills (done states, source chips)
    val onGreenSoft: Color,
    val gold: Color,
    val goldSoft: Color, // the virtues card
    val warn: Color,
    val dark: Boolean,
)

private val Light = RColors(
    canvas = Color(0xFFFFFFFF), card = Color(0xFFFFFFFF), soft = Color(0xFFF5F6F7),
    ink = Color(0xFF1D1F24), muted = Color(0xFF70747D), line = Color(0xFFE9EAED),
    green = Color(0xFF1AB65C), onGreen = Color.White, header = Color(0xFF1AB65C),
    deep = Color(0xFF17191D), link = Color(0xFF0E8A45),
    greenSoft = Color(0xFFE6F7ED), onGreenSoft = Color(0xFF0B7A3C),
    gold = Color(0xFFF5A623), goldSoft = Color(0xFFFEF4E2),
    warn = Color(0xFFD93A3F), dark = false,
)

private val Dark = RColors(
    canvas = Color(0xFF101113), card = Color(0xFF191B1E), soft = Color(0xFF24272B),
    ink = Color(0xFFF2F3F5), muted = Color(0xFFA0A5AE), line = Color(0xFF2B2E33),
    green = Color(0xFF1AB65C), onGreen = Color.White, header = Color(0xFF158F49),
    deep = Color(0xFF24272B), link = Color(0xFF4FD086),
    greenSoft = Color(0xFF17301F), onGreenSoft = Color(0xFF7FE0A9),
    gold = Color(0xFFF5A623), goldSoft = Color(0xFF33291A),
    warn = Color(0xFFFF7A7E), dark = true,
)

val LocalR = staticCompositionLocalOf { Light }

object RT {
    val colors: RColors @Composable get() = LocalR.current
}

/** Inter (OFL), cut down to the Latin letters the app uses: one even family for the whole interface. */
val Inter = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
    Font(R.font.inter_bold, FontWeight.Bold),
)

/** The Arabic fonts the person can choose from. */
fun arabicFamily(f: ArabicFont): FontFamily = FontFamily(
    Font(
        when (f) {
            ArabicFont.MADINAH -> R.font.arabic_madinah
            ArabicFont.AMIRI -> R.font.arabic_amiri
            ArabicFont.SCHEHERAZADE -> R.font.arabic_scheherazade
            ArabicFont.NASKH -> R.font.arabic_naskh
        },
    ),
)

private val base = Typography()

private val RTypography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = Inter, fontWeight = FontWeight.Bold, fontSize = 54.sp, lineHeight = 60.sp, letterSpacing = (-2).sp),
    displayMedium = base.displayMedium.copy(fontFamily = Inter, fontWeight = FontWeight.Bold, fontSize = 44.sp, lineHeight = 50.sp, letterSpacing = (-1.4).sp),
    displaySmall = base.displaySmall.copy(fontFamily = Inter, fontWeight = FontWeight.Bold, fontSize = 34.sp, lineHeight = 40.sp, letterSpacing = (-1).sp),
    headlineLarge = base.headlineLarge.copy(fontFamily = Inter, fontWeight = FontWeight.SemiBold, fontSize = 26.sp, lineHeight = 32.sp, letterSpacing = (-0.6).sp),
    headlineMedium = base.headlineMedium.copy(fontFamily = Inter, fontWeight = FontWeight.SemiBold, fontSize = 26.sp, lineHeight = 32.sp, letterSpacing = (-0.6).sp),
    headlineSmall = base.headlineSmall.copy(fontFamily = Inter, fontWeight = FontWeight.SemiBold, fontSize = 21.sp, lineHeight = 27.sp, letterSpacing = (-0.4).sp),
    titleLarge = base.titleLarge.copy(fontFamily = Inter, fontWeight = FontWeight.SemiBold, fontSize = 18.sp, lineHeight = 24.sp, letterSpacing = (-0.3).sp),
    titleMedium = base.titleMedium.copy(fontFamily = Inter, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, lineHeight = 22.sp, letterSpacing = (-0.2).sp),
    titleSmall = base.titleSmall.copy(fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 14.5.sp, lineHeight = 20.sp, letterSpacing = (-0.1).sp),
    bodyLarge = base.bodyLarge.copy(fontFamily = Inter, fontWeight = FontWeight.Normal, fontSize = 15.5.sp, lineHeight = 24.sp, letterSpacing = 0.sp),
    bodyMedium = base.bodyMedium.copy(fontFamily = Inter, fontWeight = FontWeight.Normal, fontSize = 14.sp, lineHeight = 21.sp, letterSpacing = 0.sp),
    bodySmall = base.bodySmall.copy(fontFamily = Inter, fontWeight = FontWeight.Normal, fontSize = 12.5.sp, lineHeight = 18.sp, letterSpacing = 0.sp),
    labelLarge = base.labelLarge.copy(fontFamily = Inter, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, lineHeight = 20.sp, letterSpacing = (-0.1).sp),
    labelMedium = base.labelMedium.copy(fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 12.5.sp, lineHeight = 17.sp, letterSpacing = 0.sp),
    labelSmall = base.labelSmall.copy(fontFamily = Inter, fontWeight = FontWeight.Medium, fontSize = 11.sp, lineHeight = 15.sp, letterSpacing = 0.sp),
)

@Composable
fun isDark(mode: ThemeMode) = when (mode) {
    ThemeMode.SYSTEM -> isSystemInDarkTheme()
    ThemeMode.LIGHT -> false
    ThemeMode.DARK -> true
}

@Composable
fun RuqyaTheme(mode: ThemeMode, content: @Composable () -> Unit) {
    val c = if (isDark(mode)) Dark else Light
    val scheme = if (c.dark) darkColorScheme(
        primary = c.green, onPrimary = c.onGreen, secondary = c.ink, onSecondary = c.canvas,
        background = c.canvas, onBackground = c.ink, surface = c.card, onSurface = c.ink,
        surfaceVariant = c.soft, onSurfaceVariant = c.muted, outline = c.line, outlineVariant = c.line,
        surfaceContainerHigh = c.card, surfaceContainer = c.card, surfaceContainerLow = c.card, surfaceContainerHighest = c.soft,
        primaryContainer = c.greenSoft, onPrimaryContainer = c.onGreenSoft, error = c.warn,
    ) else lightColorScheme(
        primary = c.green, onPrimary = c.onGreen, secondary = c.ink, onSecondary = c.canvas,
        background = c.canvas, onBackground = c.ink, surface = c.card, onSurface = c.ink,
        surfaceVariant = c.soft, onSurfaceVariant = c.muted, outline = c.line, outlineVariant = c.line,
        surfaceContainerHigh = c.card, surfaceContainer = c.card, surfaceContainerLow = c.card, surfaceContainerHighest = c.soft,
        primaryContainer = c.greenSoft, onPrimaryContainer = c.onGreenSoft, error = c.warn,
    )
    CompositionLocalProvider(LocalR provides c) {
        MaterialTheme(
            colorScheme = scheme,
            typography = RTypography,
            shapes = Shapes(
                small = RoundedCornerShape(12.dp), medium = RoundedCornerShape(18.dp),
                large = RoundedCornerShape(24.dp), extraLarge = RoundedCornerShape(28.dp),
            ),
            content = content,
        )
    }
}
