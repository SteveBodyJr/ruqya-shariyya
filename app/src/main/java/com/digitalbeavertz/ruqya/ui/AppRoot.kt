package com.digitalbeavertz.ruqya.ui

import com.digitalbeavertz.ruqya.ui.components.BarTab
import com.digitalbeavertz.ruqya.ui.components.BottomBar
import com.digitalbeavertz.ruqya.ui.theme.RIcons
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsTopHeight
import androidx.compose.material.icons.rounded.Home
import androidx.compose.runtime.Composable
import android.app.Activity
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.digitalbeavertz.ruqya.R
import com.digitalbeavertz.ruqya.ui.components.prefs
import com.digitalbeavertz.ruqya.ui.screens.AboutScreen
import com.digitalbeavertz.ruqya.ui.screens.DeenScreen
import com.digitalbeavertz.ruqya.ui.screens.ArticleScreen
import com.digitalbeavertz.ruqya.ui.screens.CustomizeScreen
import com.digitalbeavertz.ruqya.ui.screens.DuaScreen
import com.digitalbeavertz.ruqya.ui.screens.DuasScreen
import com.digitalbeavertz.ruqya.ui.screens.HomeScreen
import com.digitalbeavertz.ruqya.ui.screens.LearnScreen
import com.digitalbeavertz.ruqya.ui.screens.NamesScreen
import com.digitalbeavertz.ruqya.ui.screens.RunScreen
import com.digitalbeavertz.ruqya.ui.screens.SessionsScreen
import com.digitalbeavertz.ruqya.ui.screens.SettingsScreen
import com.digitalbeavertz.ruqya.ui.screens.TranslationScreen
import com.digitalbeavertz.ruqya.ui.screens.WelcomeScreen
import com.digitalbeavertz.ruqya.ui.theme.RT

private val TABS = listOf("home", "ruqya", "duas", "names", "learn")

@Composable
fun AppRoot(startRoute: String?, onStartRouteUsed: () -> Unit) {
    val p = prefs()
    if (p.language == null) {
        WelcomeScreen()
        return
    }
    if (!p.translationChosen) {
        TranslationScreen()
        return
    }
    val nav = rememberNavController()
    val entry by nav.currentBackStackEntryAsState()
    val route = entry?.destination?.route

    // Deep links from reminder notifications.
    LaunchedEffect(startRoute) {
        if (startRoute != null) {
            nav.navigate(startRoute) { launchSingleTop = true }
            onStartRouteUsed()
        }
    }

    // White status-bar icons over Home's green header (and in dark mode), dark ones elsewhere.
    val view = LocalView.current
    val lightIcons = !RT.colors.dark && route != "home"
    SideEffect {
        (view.context as? Activity)?.window?.let { WindowCompat.getInsetsController(it, view).isAppearanceLightStatusBars = lightIcons }
    }

    Box(Modifier.fillMaxSize().background(RT.colors.canvas)) {
        NavHost(nav, startDestination = "home", modifier = Modifier.fillMaxSize()) {
            composable("home") { HomeScreen(nav) }
            composable("ruqya") { SessionsScreen(nav) }
            composable("duas") { DuasScreen(nav) }
            composable("names") { NamesScreen() }
            composable("learn") { LearnScreen(nav) }
            composable("settings") { SettingsScreen(nav) }
            composable("about") { AboutScreen(nav) }
            composable("deen") { DeenScreen(nav) }
            composable("run/{id}", arguments = listOf(navArgument("id") { type = NavType.StringType })) {
                RunScreen(nav, it.arguments?.getString("id").orEmpty())
            }
            composable("dua/{id}", arguments = listOf(navArgument("id") { type = NavType.StringType })) {
                DuaScreen(nav, it.arguments?.getString("id").orEmpty())
            }
            composable("customize/{id}", arguments = listOf(navArgument("id") { type = NavType.StringType })) {
                CustomizeScreen(nav, it.arguments?.getString("id").orEmpty())
            }
            composable("article/{id}", arguments = listOf(navArgument("id") { type = NavType.StringType })) {
                ArticleScreen(nav, it.arguments?.getString("id").orEmpty())
            }
        }
        // Screens scroll under the status bar: keep it readable with a strip of the canvas colour
        // (not on Home, whose green header sits there).
        if (route != "home") {
            Box(Modifier.fillMaxWidth().windowInsetsTopHeight(WindowInsets.statusBars).background(RT.colors.canvas))
        }
        AnimatedVisibility(
            visible = route in TABS,
            enter = fadeIn() + slideInVertically { it },
            exit = fadeOut() + slideOutVertically { it },
            modifier = Modifier.align(Alignment.BottomCenter),
        ) { Tabs(nav, route) }
    }
}

@Composable
private fun Tabs(nav: NavHostController, route: String?) = BottomBar(
    listOf(
        BarTab("home", stringResource(R.string.tab_home), RIcons.Home),
        BarTab("ruqya", stringResource(R.string.tab_ruqya), RIcons.Quran),
        BarTab("duas", stringResource(R.string.tab_duas), RIcons.Duas),
        BarTab("names", stringResource(R.string.tab_names), RIcons.Names),
        BarTab("learn", stringResource(R.string.tab_learn), RIcons.Learn),
    ),
    route,
) { nav.goTab(it) }

private fun NavHostController.goTab(route: String) {
    navigate(route) {
        popUpTo("home") { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
