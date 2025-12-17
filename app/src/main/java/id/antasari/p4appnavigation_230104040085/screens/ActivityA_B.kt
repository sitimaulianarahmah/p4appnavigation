package id.antasari.p4appnavigation_230104040085.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ActivityAScreen(navController: NavController) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Activity A", style = MaterialTheme.typography.headlineSmall)
        Text("Tekan tombol di bawah untuk menuju Activity B")
        Button(onClick = { navController.navigate("activity_b") }, modifier = Modifier.fillMaxWidth()) {
            Text("Ke Activity B")
        }
    }
}

@Composable
fun ActivityBScreen(navController: NavController) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Activity B", style = MaterialTheme.typography.headlineSmall)
        Button(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth()) {
            Text("Kembali ke Activity A")
        }
    }
}
