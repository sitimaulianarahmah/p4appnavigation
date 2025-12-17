package id.antasari.p4appnavigation_230104040085.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ResultScreen(navController: NavController) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Hasil Akhir Navio App", style = MaterialTheme.typography.headlineSmall)
        Text("Aplikasi ini telah menunjukkan cara kerja Navigation Compose:")
        Text("• Navigasi antar Activity (A-B)")
        Text("• Pengiriman data antar layar (C-D)")
        Text("• Manajemen Back Stack (Step 1-3)")
        Text("• Hub dengan Fragment dan Intent Demo")
        Button(onClick = { navController.navigate("home") }, modifier = Modifier.fillMaxWidth()) {
            Text("Kembali ke Home")
        }
    }
}
