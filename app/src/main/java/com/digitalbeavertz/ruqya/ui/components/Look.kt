package com.digitalbeavertz.ruqya.ui.components

import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.digitalbeavertz.ruqya.ui.theme.RT
import com.digitalbeavertz.ruqya.ui.theme.RIcons

// The look shared by the Deen apps: a fresh green header, soft grey circles with two-tone icons,
// dark swipe cards and a rounded bottom bar. Flat colours only: no gradients, no photos, no emoji.

/** Text on the white parts of the green header, which stay white in dark mode. */
val OnWhite = Color(0xFF1D1F24)
val OnWhiteMuted = Color(0xFF70747D)
val BrandGreen = Color(0xFF1AB65C)

/** Thin mosque arches, one inside the other: the only decoration on the green header and the dark cards. */
fun DrawScope.arches(color: Color, cx: Float, base: Float, halfWidth: Float, height: Float, gap: Float, count: Int) {
    val stroke = Stroke(width = 1.2.dp.toPx())
    for (i in 0 until count) {
        val hw = halfWidth + i * gap
        val h = height + i * gap * 1.25f
        val p = Path().apply {
            moveTo(cx - hw, base)
            lineTo(cx - hw, base - h * 0.42f)
            cubicTo(cx - hw, base - h * 0.74f, cx - hw * 0.34f, base - h * 0.84f, cx, base - h)
            cubicTo(cx + hw * 0.34f, base - h * 0.84f, cx + hw, base - h * 0.74f, cx + hw, base - h * 0.42f)
            lineTo(cx + hw, base)
        }
        drawPath(p, color, style = stroke)
    }
}

/** The green header with rounded lower corners. */
@Composable
fun GreenHeader(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    val c = RT.colors
    Box(
        modifier.fillMaxWidth().clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp)).background(c.header)
            .drawBehind {
                arches(Color.White.copy(alpha = 0.16f), size.width * 0.80f, size.height, 22.dp.toPx(), 74.dp.toPx(), 22.dp.toPx(), 6)
            },
        content = content,
    )
}

/** A square button on the green header. */
@Composable
fun SquareButton(icon: ImageVector, label: String, fill: Color, tint: Color, size: Dp, onClick: () -> Unit) {
    Box(Modifier.size(size).clip(RoundedCornerShape(14.dp)).background(fill).clickable(onClick = onClick), contentAlignment = Alignment.Center) {
        Icon(icon, label, tint = tint, modifier = Modifier.size(24.dp))
    }
}

/** The white bar inside the green header. */
@Composable
fun HeaderBar(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    Row(modifier.height(60.dp).clip(RoundedCornerShape(14.dp)).background(Color.White), verticalAlignment = Alignment.CenterVertically) { content() }
}

@Composable
fun HeaderRule() = Box(Modifier.width(1.dp).height(30.dp).background(Color(0xFFE9EAED)))

/** A small label over a value on the white bar; with an icon before it where there is room. */
@Composable
fun HeaderItem(icon: ImageVector?, label: String, value: String, modifier: Modifier, onClick: () -> Unit) {
    Row(modifier.fillMaxHeight().clickable(onClick = onClick).padding(horizontal = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        if (icon != null) {
            Icon(icon, null, tint = BrandGreen, modifier = Modifier.size(23.dp))
            Spacer(Modifier.width(7.dp))
        }
        Column {
            Text(label, style = MaterialTheme.typography.labelSmall, color = OnWhiteMuted, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(value, style = MaterialTheme.typography.titleMedium.copy(fontFeatureSettings = "tnum"), color = OnWhite, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

/** A round two-tone icon over its label; the label takes up to two centred lines. */
@Composable
fun RoundLink(icon: ImageVector, label: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val c = RT.colors
    Column(
        modifier.clip(RoundedCornerShape(16.dp)).clickable(onClick = onClick).padding(vertical = 4.dp, horizontal = 2.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(Modifier.size(64.dp).clip(CircleShape).background(c.soft), contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = c.green, modifier = Modifier.size(34.dp))
        }
        Spacer(Modifier.height(8.dp))
        Text(label, style = MaterialTheme.typography.labelMedium, color = c.ink, maxLines = 2, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center)
    }
}

/** A number in a soft circle; [filled] when it is done. */
@Composable
fun NumberCircle(text: String, size: Dp = 36.dp, filled: Boolean = false) {
    val c = RT.colors
    Box(Modifier.size(size).clip(CircleShape).background(if (filled) c.green else c.greenSoft), contentAlignment = Alignment.Center) {
        // The number fits the circle at any text size.
        val scale = LocalDensity.current.fontScale.coerceAtLeast(1f)
        val sp = (if (text.length > 4) 9.5f else if (text.length > 2) 11f else 13f) / scale.coerceAtLeast(1f) * scale.coerceAtMost(1.1f)
        Text(text, color = if (filled) Color.White else c.onGreenSoft, maxLines = 1, style = MaterialTheme.typography.labelLarge.copy(fontSize = sp.sp, letterSpacing = 0.sp))
    }
}

/**
 * One dark card in the swipe row: a label, a line, one big word or number and one button.
 * [arabic] draws the big word in an Arabic font.
 */
class Feature(
    val id: String, val tag: String, val title: String, val big: String, val unit: String, val note: String,
    val button: String, val arabic: TextStyle? = null, val onClick: () -> Unit,
)

@Composable
fun FeatureRow(items: List<Feature>, side: Dp = 16.dp) {
    val c = RT.colors
    val state = rememberPagerState { items.size }
    HorizontalPager(
        state, Modifier.padding(top = 18.dp), contentPadding = PaddingValues(start = side, end = if (items.size > 1) 40.dp else side),
        pageSpacing = 12.dp, key = { items.getOrNull(it)?.id ?: it },
    ) { i -> items.getOrNull(i)?.let { FeatureCard(it) } }
    if (items.size > 1) {
        Row(Modifier.fillMaxWidth().padding(top = 12.dp), horizontalArrangement = Arrangement.Center) {
            items.indices.forEach { i ->
                Box(Modifier.padding(horizontal = 4.dp).size(8.dp).clip(CircleShape).background(if (i == state.currentPage) c.green else c.line))
            }
        }
    }
}

@Composable
private fun FeatureCard(f: Feature) {
    val c = RT.colors
    Column(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(18.dp)).background(c.deep).clickable(onClick = f.onClick)
            .drawBehind { arches(Color.White.copy(alpha = 0.10f), size.width * 0.82f, size.height, 18.dp.toPx(), 60.dp.toPx(), 18.dp.toPx(), 5) }
            .padding(16.dp),
    ) {
        Text(
            f.tag, style = MaterialTheme.typography.labelMedium, color = OnWhite, maxLines = 1,
            modifier = Modifier.clip(RoundedCornerShape(50)).background(Color.White).padding(horizontal = 11.dp, vertical = 5.dp),
        )
        Spacer(Modifier.height(14.dp))
        Text(f.title, style = MaterialTheme.typography.titleMedium, color = Color.White, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Row(Modifier.height(with(LocalDensity.current) { 56.sp.toDp() }), verticalAlignment = Alignment.CenterVertically) {
            if (f.arabic != null) Text(f.big, style = f.arabic, color = Color.White, maxLines = 1, softWrap = false)
            else Text(f.big, style = MaterialTheme.typography.displayMedium, color = Color.White, maxLines = 1)
            if (f.unit.isNotEmpty()) Text(f.unit, style = MaterialTheme.typography.titleMedium, color = Color.White, maxLines = 1, modifier = Modifier.padding(start = 8.dp, top = 12.dp))
        }
        Spacer(Modifier.height(6.dp))
        Row(Modifier.heightIn(min = 40.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                f.note, style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.8f), minLines = 2, maxLines = 2,
                overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f),
            )
            Spacer(Modifier.width(12.dp))
            Text(
                f.button, style = MaterialTheme.typography.labelLarge, color = Color.White, maxLines = 1,
                modifier = Modifier.clip(RoundedCornerShape(50)).background(BrandGreen).clickable(onClick = f.onClick).padding(horizontal = 18.dp, vertical = 10.dp),
            )
        }
    }
}

/** A thin progress bar. */
@Composable
fun Bar(fraction: Float, modifier: Modifier = Modifier, color: Color = RT.colors.green, track: Color = RT.colors.soft) {
    Box(modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50)).background(track)) {
        Box(Modifier.fillMaxWidth(fraction.coerceIn(0f, 1f)).height(8.dp).clip(RoundedCornerShape(50)).background(color))
    }
}

/** A row that leads to another place: icon, title, a line under it and an arrow. */
@Composable
fun LinkCard(icon: ImageVector, title: String, sub: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val c = RT.colors
    val shape = RoundedCornerShape(16.dp)
    Row(
        modifier.fillMaxWidth().clip(shape).background(c.card).border(1.dp, c.line, shape).clickable(onClick = onClick).padding(14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(Modifier.size(44.dp).clip(CircleShape).background(c.soft), contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = c.green, modifier = Modifier.size(24.dp))
        }
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = c.ink)
            Text(sub, style = MaterialTheme.typography.bodySmall, color = c.muted)
        }
        Icon(RIcons.Next, null, tint = c.muted, modifier = Modifier.size(22.dp))
    }
}

/** One entry of the bottom bar. */
class BarTab(val route: String, val label: String, val icon: ImageVector)

/** The bottom bar: rounded upper corners and a small green drop over the open tab. */
@Composable
fun BottomBar(tabs: List<BarTab>, current: String?, onTab: (String) -> Unit) {
    val c = RT.colors
    Surface(color = c.card, shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp), shadowElevation = 14.dp) {
        Row(Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 4.dp).padding(bottom = 6.dp)) {
            tabs.forEach { t ->
                val on = t.route == current
                Column(
                    Modifier.weight(1f).clip(RoundedCornerShape(16.dp)).selectable(on, role = Role.Tab) { onTab(t.route) },
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(Modifier.size(22.dp, 7.dp).clip(RoundedCornerShape(bottomStart = 11.dp, bottomEnd = 11.dp)).background(if (on) c.green else c.card))
                    Spacer(Modifier.height(5.dp))
                    Icon(t.icon, null, tint = if (on) c.green else c.muted, modifier = Modifier.size(25.dp))
                    Spacer(Modifier.height(4.dp))
                    // Five labels share the width, so they stop growing before they would be cut off.
                    val scale = LocalDensity.current.fontScale.coerceAtLeast(1f)
                    val base = MaterialTheme.typography.labelSmall
                    Text(t.label, style = base.copy(fontSize = base.fontSize * (scale.coerceAtMost(1.1f) / scale)), color = if (on) c.link else c.muted, maxLines = 1, softWrap = false, modifier = Modifier.wrapContentWidth(unbounded = true))
                }
            }
        }
    }
}
