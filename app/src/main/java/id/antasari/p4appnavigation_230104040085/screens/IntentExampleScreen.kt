package id.antasari.p4appnavigation_230104040085.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun IntentExampleScreen(navController: NavController) {
    val context = LocalContext.current

    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Implicit Intent Demo", style = MaterialTheme.typography.headlineSmall)
        Button(onClick = {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
            context.startActivity(intent)
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Buka Browser")
        }

        Button(onClick = {
            val share = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Halo, ini contoh Share dari Navio App!")
            }
            context.startActivity(Intent.createChooser(share, "Bagikan via"))
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Bagikan Pesan")
        }

        Button(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth()) {
            Text("Kembali")
        }
    }
}
