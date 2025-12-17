package id.antasari.p4appnavigation_230104040085.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun FragmentDemoScreen(navController: NavController) {
    var selected by remember { mutableStateOf(1) }

    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Fragment Demo", style = MaterialTheme.typography.headlineSmall)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { selected = 1 }) { Text("Frag A") }
            Button(onClick = { selected = 2 }) { Text("Frag B") }
            Button(onClick = { selected = 3 }) { Text("Frag C") }
        }
        Spacer(Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .background(
                    when (selected) {
                        1 -> Color(0xFFECE2E1)
                        2 -> Color(0xFFD8E2DC)
                        else -> Color(0xFFEFEFEF)
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("Tampilan Fragment $selected")
        }
        Button(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth()) {
            Text("Kembali")
        }
    }
}
