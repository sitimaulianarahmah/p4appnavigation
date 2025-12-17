package id.antasari.p4appnavigation_230104040085.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun ImplicitIntentScreen(navController: NavController) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Implicit Intent Demo")

        Button(onClick = {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
            context.startActivity(intent)
        }) { Text("Open Google in Browser") }

        Button(onClick = {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:08123456789"))
            context.startActivity(intent)
        }) { Text("Open Phone Dialer") }

        Button(onClick = {
            val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:example@gmail.com"))
            intent.putExtra(Intent.EXTRA_SUBJECT, "Test Email from Compose App")
            context.startActivity(intent)
        }) { Text("Send Email") }

        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = { navController.navigateUp() }) { Text("Back to Home") }
    }
}
