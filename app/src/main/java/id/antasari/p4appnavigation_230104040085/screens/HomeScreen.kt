package id.antasari.p4appnavigation_230104040085.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Beranda Navio App", style = MaterialTheme.typography.headlineSmall)
        Button(onClick = { onNavigate("activity_a") }, modifier = Modifier.fillMaxWidth()) {
            Text("Navigasi A → B")
        }
        Button(onClick = { onNavigate("activity_c") }, modifier = Modifier.fillMaxWidth()) {
            Text("Kirim Data C → D")
        }
        Button(onClick = { onNavigate("back_step1") }, modifier = Modifier.fillMaxWidth()) {
            Text("Demo Back Stack")
        }
        Button(onClick = { onNavigate("hub") }, modifier = Modifier.fillMaxWidth()) {
            Text("Hub (Fragment & Intent Demo)")
        }
    }
}
