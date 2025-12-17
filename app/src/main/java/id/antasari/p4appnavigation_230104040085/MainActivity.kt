package id.antasari.p4appnavigation_230104040085

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import id.antasari.p4appnavigation_230104040085.nav.NavGraph
import id.antasari.p4appnavigation_230104040085.ui.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                Surface {
                    NavGraph()
                }
            }
        }
    }
}
