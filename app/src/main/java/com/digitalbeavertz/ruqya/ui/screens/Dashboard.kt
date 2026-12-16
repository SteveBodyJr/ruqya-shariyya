package com.digitalbeavertz.ruqya.ui.screens

import com.digitalbeavertz.ruqya.ui.components.Feature
import com.digitalbeavertz.ruqya.ui.components.FeatureRow
import com.digitalbeavertz.ruqya.ui.components.GreenHeader
import com.digitalbeavertz.ruqya.ui.components.HeaderBar
import com.digitalbeavertz.ruqya.ui.components.HeaderItem
import com.digitalbeavertz.ruqya.ui.components.HeaderRule
import com.digitalbeavertz.ruqya.ui.components.IconBadge
import com.digitalbeavertz.ruqya.ui.components.LinkCard
import com.digitalbeavertz.ruqya.ui.components.RoundLink
import com.digitalbeavertz.ruqya.ui.components.SectionTitle
import com.digitalbeavertz.ruqya.ui.components.SquareButton
import com.digitalbeavertz.ruqya.ui.theme.RIcons
import com.digitalbeavertz.ruqya.ui.theme.arabicFamily
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDirection
import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.digitalbeavertz.ruqya.R
import com.digitalbeavertz.ruqya.core.DailyReminder
import com.digitalbeavertz.ruqya.core.Dates
import com.digitalbeavertz.ruqya.core.nextReminder
import com.digitalbeavertz.ruqya.core.streak
import com.digitalbeavertz.ruqya.data.Routine
import com.digitalbeavertz.ruqya.data.Session
import com.digitalbeavertz.ruqya.notify.Reminders
import com.digitalbeavertz.ruqya.ui.components.AyahArabic
import com.digitalbeavertz.ruqya.ui.components.BottomBarSpace
import com.digitalbeavertz.ruqya.ui.components.RCard
import com.digitalbeavertz.ruqya.ui.components.ScreenPadding
import com.digitalbeavertz.ruqya.ui.components.content
import com.digitalbeavertz.ruqya.ui.components.hhmm
import com.digitalbeavertz.ruqya.ui.components.iconFor
import com.digitalbeavertz.ruqya.ui.components.lang
import com.digitalbeavertz.ruqya.ui.components.prefs
import com.digitalbeavertz.ruqya.ui.components.t
import com.digitalbeavertz.ruqya.ui.theme.RT
import kotlinx.coroutines.delay
import java.time.Duration
import java.time.LocalDateTime
import java.time.ZoneId

@Composable
fun HomeScreen(nav: NavHostController) {
    val c = RT.colors
    val p = prefs()
    val content = content()
    val l = lang()
    var now by remember { mutableStateOf(LocalDateTime.now()) }
    LaunchedEffect(Unit) {
        while (true) {
            now = LocalDateTime.now()
            delay(1000 - System.currentTimeMillis() % 1000)
        }
    }
    val today = now.toLocalDate()
    val inRow = streak(p.activeDays, today)

    Box(Modifier.fillMaxSize()) {
        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = BottomBarSpace)) {
            item { HomeHeader(nav, now) }
            item { FeatureRow(features(nav, now, inRow), ScreenPadding) }

            // ---- Ruqya: the first four sessions, the rest behind "See all".
            item {
                Column(Modifier.padding(horizontal = ScreenPadding)) {
                    SectionTitle(stringResource(R.string.tab_ruqya), action = stringResource(R.string.see_all)) { nav.goTabFromHome("ruqya") }
                    Row(Modifier.fillMaxWidth()) {
                        content.sessions.take(4).forEach { s ->
                            RoundLink(iconFor(s.icon), s.title.t(), Modifier.weight(1f)) { nav.navigate("run/${s.id}") }
                        }
                    }
                }
            }

            // ---- Today's adhkar with their reminders.
            item {
                SectionTitle(
                    stringResource(R.string.schedule_today), Modifier.padding(horizontal = ScreenPadding),
                    action = stringResource(R.string.choose_adhkar),
                ) { nav.navigate("customize/morning") }
                ScheduleList(content.routines, nav, today)
            }

            item { Column(Modifier.padding(horizontal = ScreenPadding).padding(top = 12.dp)) { AudioPackCard(compact = true) } }

            item {
                SectionTitle(stringResource(R.string.guidance), Modifier.padding(horizontal = ScreenPadding), action = stringResource(R.string.see_all)) { nav.goTabFromHome("learn") }
                GuidanceGrid(nav)
            }

            content.passages["isra_82"]?.let { verse ->
                item {
                    Column(Modifier.padding(horizontal = ScreenPadding).padding(top = 18.dp)) {
                        RCard(fill = c.greenSoft) {
                            verse.ayahs.forEach { a ->
                                AyahArabic(a, size = (p.arabicSize * 0.85f).toInt())
                                Spacer(Modifier.height(8.dp))
                                Text(a.meaning(l), style = MaterialTheme.typography.bodyMedium, color = c.ink)
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(verse.name.t() + " · " + verse.reference, style = MaterialTheme.typography.labelMedium, color = c.onGreenSoft)
                        }
                    }
                }
            }

            // ---- Deen: the family of Islamic apps.
            item {
                LinkCard(
                    RIcons.Apps, stringResource(R.string.deen_title), stringResource(R.string.deen_sub),
                    Modifier.padding(horizontal = ScreenPadding).padding(top = 12.dp),
                ) { nav.navigate("deen") }
            }
        }
        // Keeps the white clock and signal icons readable when the page is scrolled.
        Box(Modifier.fillMaxWidth().windowInsetsTopHeight(WindowInsets.statusBars).background(c.header))
    }
}

/** The dark swipe cards: today's routines, the next one to read, and the name of the day. */
@Composable
private fun features(nav: NavHostController, now: LocalDateTime, inRow: Int): List<Feature> {
    val p = prefs()
    val content = content()
    val today = now.toLocalDate()
    val routines = content.routines
    val doneToday = routines.count { p.lastDone(it.id) == today }
    // The routine of this time of day, unless it has been read; then the first one left.
    val byTime = when (now.hour) { in 3..14 -> "morning"; in 15..20 -> "evening"; else -> "bedtime" }
    val open = routines.firstOrNull { it.id == byTime && p.lastDone(it.id) != today } ?: routines.firstOrNull { p.lastDone(it.id) != today } ?: routines.first()
    val name = content.names.list[today.dayOfYear % content.names.list.size]
    return listOf(
        Feature(
            "today", stringResource(R.string.schedule_today), stringResource(R.string.read_today), "$doneToday", stringResource(R.string.of_total, routines.size),
            if (inRow > 0) pluralStringResource(R.plurals.days_in_a_row, inRow, inRow) else stringResource(R.string.routines_note),
            stringResource(R.string.start),
        ) { nav.navigate("run/${open.id}") },
        Feature(
            "name", stringResource(R.string.name_of_day), name.translit, name.ar, "", name.meaning.t(), stringResource(R.string.open_it),
            arabic = TextStyle(fontFamily = arabicFamily(com.digitalbeavertz.ruqya.ui.components.proseFont(p.arabicFont)), fontSize = 34.sp, lineHeight = 56.sp, textDirection = TextDirection.Rtl),
        ) { nav.goTabFromHome("names") },
    )
}

/** The green header: today's dates, the time left until the next adhkar, and the three daily times. */
@Composable
private fun HomeHeader(nav: NavHostController, now: LocalDateTime) {
    val p = prefs()
    val content = content()
    val l = lang()
    val zone = ZoneId.systemDefault()
    val next = nextReminder(Routine.entries.map { DailyReminder(it.id, p.reminderMinute(it)) }, now.atZone(zone))
    GreenHeader {
        Column(Modifier.fillMaxWidth().statusBarsPadding().padding(start = 20.dp, end = 20.dp, top = 10.dp, bottom = 22.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(Dates.hijri(now.toLocalDate(), l) + "  ·  " + Dates.gregorian(now.toLocalDate(), l), style = MaterialTheme.typography.bodySmall, color = Color.White)
                    Spacer(Modifier.height(3.dp))
                    Text(stringResource(R.string.app_name), style = MaterialTheme.typography.titleMedium, color = Color.White)
                }
                Spacer(Modifier.width(12.dp))
                SquareButton(RIcons.Tune, stringResource(R.string.settings), Color.White.copy(alpha = 0.2f), Color.White, 44.dp) { nav.navigate("settings") }
            }
            Spacer(Modifier.height(20.dp))
            if (next != null) {
                val routine = content.session(next.first.id)
                val left = Duration.between(now.atZone(zone), next.second).coerceAtLeast(Duration.ZERO)
                Text(stringResource(R.string.next_label, routine?.title?.t().orEmpty()), style = MaterialTheme.typography.titleMedium, color = Color.White)
                Text(
                    "%02d:%02d:%02d".format(left.toHours(), left.toMinutesPart(), left.toSecondsPart()),
                    style = MaterialTheme.typography.displayLarge.copy(fontFeatureSettings = "tnum"), color = Color.White, maxLines = 1,
                )
                Text(routine?.subtitle?.t().orEmpty(), style = MaterialTheme.typography.titleSmall, color = Color.White)
                Spacer(Modifier.height(18.dp))
            }
            HeaderBar(Modifier.fillMaxWidth()) {
                val wide = LocalDensity.current.fontScale < 1.15f
                Row(verticalAlignment = Alignment.CenterVertically) {
                    HeaderItem(RIcons.Sun.takeIf { wide }, stringResource(R.string.tile_morning), hhmm(p.reminderMinute(Routine.MORNING)), Modifier.weight(1f)) { nav.navigate("run/morning") }
                    HeaderRule()
                    HeaderItem(RIcons.Sunset.takeIf { wide }, stringResource(R.string.tile_evening), hhmm(p.reminderMinute(Routine.EVENING)), Modifier.weight(1f)) { nav.navigate("run/evening") }
                    HeaderRule()
                    HeaderItem(RIcons.Bed.takeIf { wide }, stringResource(R.string.tile_bedtime), hhmm(p.reminderMinute(Routine.BEDTIME)), Modifier.weight(1f)) { nav.navigate("run/bedtime") }
                }
            }
        }
    }
}

/** Today's routines like a prayer-times list: time, done tick and the reminder switch. */
@Composable
private fun ScheduleList(routines: List<Session>, nav: NavHostController, today: java.time.LocalDate) {
    val c = RT.colors
    val p = prefs()
    val context = LocalContext.current
    var pending by remember { mutableStateOf<Routine?>(null) }
    val ask = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        pending?.let { if (granted) { p.setReminderOn(it, true); Reminders.schedule(context) } }
        pending = null
    }
    RCard(Modifier.padding(horizontal = ScreenPadding), padding = 4.dp) {
        routines.forEachIndexed { i, r ->
            val routine = Routine.of(r.id) ?: return@forEachIndexed
            if (i > 0) HorizontalDivider(Modifier.padding(horizontal = 12.dp), color = c.line)
            val done = p.lastDone(r.id) == today
            val times = p.timesDone(r.id)
            val chosen = r.chosen(p.chosenSteps(r.id)).size
            Row(
                Modifier.fillMaxWidth().clickable { nav.navigate("run/${r.id}") }.padding(start = 12.dp, end = 12.dp, top = 10.dp, bottom = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                IconBadge(iconFor(r.icon), 40.dp)
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(r.title.t(), style = MaterialTheme.typography.titleSmall, color = c.ink)
                    Text(
                        hhmm(p.reminderMinute(routine)) + "  ·  " + pluralStringResource(R.plurals.adhkar_count, chosen, chosen) +
                            (if (times > 0) "  ·  " + pluralStringResource(R.plurals.times_done, times, times) else ""),
                        style = MaterialTheme.typography.bodySmall, color = c.muted,
                    )
                }
                if (done) {
                    Icon(RIcons.Done, stringResource(R.string.done_today), tint = c.green, modifier = Modifier.size(22.dp))
                    Spacer(Modifier.width(4.dp))
                }
                Switch(
                    checked = p.reminderOn(routine),
                    onCheckedChange = { on ->
                        if (on && Build.VERSION.SDK_INT >= 33) {
                            pending = routine
                            ask.launch(Manifest.permission.POST_NOTIFICATIONS)
                        } else {
                            p.setReminderOn(routine, on)
                            Reminders.schedule(context)
                        }
                    },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = c.onGreen, checkedTrackColor = c.green,
                        uncheckedTrackColor = c.soft, uncheckedBorderColor = c.line, uncheckedThumbColor = c.muted,
                    ),
                )
            }
        }
    }
}

/** The first Learn articles, two in a row. */
@Composable
private fun GuidanceGrid(nav: NavHostController) {
    val c = RT.colors
    Column(Modifier.padding(horizontal = ScreenPadding), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        content().articles.take(4).chunked(2).forEach { pair ->
            Row(Modifier.height(IntrinsicSize.Max), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                pair.forEach { a ->
                    RCard(Modifier.weight(1f).fillMaxHeight(), onClick = { nav.navigate("article/${a.id}") }, padding = 14.dp) {
                        IconBadge(iconFor(a.icon), 40.dp)
                        Spacer(Modifier.height(10.dp))
                        Text(a.title.t(), style = MaterialTheme.typography.titleSmall, color = c.ink, maxLines = 3)
                    }
                }
                if (pair.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

/** Opens a tab from Home the same way the bottom bar does. */
private fun NavHostController.goTabFromHome(route: String) {
    navigate(route) {
        popUpTo("home") { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
