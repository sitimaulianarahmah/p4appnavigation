package id.antasari.p4appnavigation_230104040085.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HubScreen(navController: NavController) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Hub Screen", style = MaterialTheme.typography.headlineSmall)
        Text("Dari sini, kamu dapat membuka demo Fragment, Intent, dan Hasil Akhir.")
        Button(onClick = { navController.navigate("fragment_demo") }, modifier = Modifier.fillMaxWidth()) {
            Text("Fragment Demo")
        }
        Button(onClick = { navController.navigate("intent_demo") }, modifier = Modifier.fillMaxWidth()) {
            Text("Intent Demo")
        }
        Button(onClick = { navController.navigate("result") }, modifier = Modifier.fillMaxWidth()) {
            Text("Result (Hasil Akhir)")
        }
    }
}
