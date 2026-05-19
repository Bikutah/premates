package ar.com.premates

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import ar.com.premates.presentation.navigation.PrematesRoute
import ar.com.premates.presentation.ui.components.PrematesScaffold
import ar.com.premates.presentation.ui.components.UnderConstructionScreen
import ar.com.premates.presentation.ui.home.HomeScreen
import ar.com.premates.presentation.ui.login.LoginScreen
import ar.com.premates.presentation.ui.meta.MetaScreen
import ar.com.premates.presentation.ui.splash.SplashScreen
import ar.com.premates.presentation.ui.theme.PrematesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PrematesTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                NavHost(navController, startDestination = PrematesRoute.Splash.route) {
                    composable(
                        route          = PrematesRoute.Splash.route,
                        exitTransition = { fadeOut(tween(400)) }
                    ) {
                        SplashScreen(
                            onFinished = {
                                navController.navigate(PrematesRoute.Login.route) {
                                    popUpTo(PrematesRoute.Splash.route) { inclusive = true }
                                }
                            }
                        )
                    }

                    // Login queda AFUERA del Scaffold
                    composable(PrematesRoute.Login.route) {
                        LoginScreen(
                            onLoginSuccess = {
                                navController.navigate(PrematesRoute.Home.route) {
                                    popUpTo(PrematesRoute.Login.route) { inclusive = true }
                                }
                            }
                        )
                    }

                    composable(
                        route            = PrematesRoute.Home.route,
                        enterTransition  = { fadeIn(tween(300)) },
                        exitTransition   = { fadeOut(tween(200)) }
                    ) {
                        PrematesScaffold(
                            currentRoute = currentRoute,
                            onNavigate   = { navController.navigate(it) }
                        ) { padding ->
                            HomeScreen(padding)
                        }
                    }

                    composable(
                        route            = PrematesRoute.Meta.route,
                        enterTransition  = { fadeIn(tween(300)) },
                        exitTransition   = { fadeOut(tween(200)) }
                    ) {
                        PrematesScaffold(
                            currentRoute = currentRoute,
                            onNavigate   = { navController.navigate(it) }
                        ) { padding ->
                            MetaScreen(padding)
                        }
                    }

                    composable(
                        route            = PrematesRoute.Live.route,
                        enterTransition  = { fadeIn(tween(300)) },
                        exitTransition   = { fadeOut(tween(200)) }
                    ) {
                        PrematesScaffold(
                            currentRoute = currentRoute,
                            onNavigate   = { navController.navigate(it) }
                        ) { padding ->
                            UnderConstructionScreen(title = "En vivo", padding = padding)
                        }
                    }

                    composable(
                        route            = PrematesRoute.Nearby.route,
                        enterTransition  = { fadeIn(tween(300)) },
                        exitTransition   = { fadeOut(tween(200)) }
                    ) {
                        PrematesScaffold(
                            currentRoute = currentRoute,
                            onNavigate   = { navController.navigate(it) }
                        ) { padding ->
                            UnderConstructionScreen(title = "Cerca", padding = padding)
                        }
                    }
                }
            }
        }
    }
}