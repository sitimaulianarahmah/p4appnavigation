package id.antasari.p4appnavigation_230104040085.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ActivityCScreen(navController: NavController) {
    var input by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Activity C", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(value = input, onValueChange = { input = it }, label = { Text("Masukkan Pesan") })
        Button(onClick = {
            navController.currentBackStackEntry?.savedStateHandle?.set("message", input)
            navController.navigate("activity_d")
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Kirim ke D")
        }
    }
}

@Composable
fun ActivityDScreen(navController: NavController) {
    val message = navController.previousBackStackEntry?.savedStateHandle?.get<String>("message") ?: "(tidak ada data)"
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Activity D", style = MaterialTheme.typography.headlineSmall)
        Text("Pesan diterima: $message")
        Button(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth()) {
            Text("Kembali ke C")
        }
    }
}
