package id.antasari.p4appnavigation_230104040085.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun BackStepScreen(navController: NavController, step: Int) {
    val next = when (step) {
        1 -> "back_step2"
        2 -> "back_step3"
        else -> null
    }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Back Stack Step $step", style = MaterialTheme.typography.headlineSmall)
        next?.let {
            Button(onClick = { navController.navigate(it) }, modifier = Modifier.fillMaxWidth()) {
                Text("Ke Step ${step + 1}")
            }
        }
        Button(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth()) {
            Text("Kembali")
        }
    }
}
