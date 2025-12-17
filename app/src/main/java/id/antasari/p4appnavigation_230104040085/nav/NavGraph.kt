package id.antasari.p4appnavigation_230104040085.nav

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import id.antasari.p4appnavigation_230104040085.screens.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph() {
    val navController = rememberNavController()

    Scaffold(
        topBar = { TopAppBar(title = { Text("🌸 Navio Application") }) }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Route.Home.path,
            modifier = Modifier.padding(padding)
        ) {
            composable(Route.Home.path) { HomeScreen { navController.navigate(it) } }
            composable(Route.ActivityA.path) { ActivityAScreen(navController) }
            composable(Route.ActivityB.path) { ActivityBScreen(navController) }
            composable(Route.ActivityC.path) { ActivityCScreen(navController) }
            composable(Route.ActivityD.path) { ActivityDScreen(navController) }
            composable(Route.BackStep1.path) { BackStepScreen(navController, 1) }
            composable(Route.BackStep2.path) { BackStepScreen(navController, 2) }
            composable(Route.BackStep3.path) { BackStepScreen(navController, 3) }
            composable(Route.Hub.path) { HubScreen(navController) }
            composable(Route.FragmentDemo.path) { FragmentDemoScreen(navController) }
            composable(Route.IntentDemo.path) { IntentExampleScreen(navController) }
            composable(Route.Result.path) { ResultScreen(navController) }
        }
    }
}
