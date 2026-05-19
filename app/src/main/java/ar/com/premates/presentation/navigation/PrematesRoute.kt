package ar.com.premates.presentation.navigation

sealed class PrematesRoute(val route: String) {
    data object Splash   : PrematesRoute("splash")
    data object Login    : PrematesRoute("login")
    data object Home     : PrematesRoute("home")
    data object Live     : PrematesRoute("live")
    data object Nearby   : PrematesRoute("nearby")
    data object Meta     : PrematesRoute("meta")
    data object Settings : PrematesRoute("settings")
}
