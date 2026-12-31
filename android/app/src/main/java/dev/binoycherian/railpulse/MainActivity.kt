package dev.binoycherian.railpulse
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import dev.binoycherian.railpulse.ui.RailPulseApp
import dev.binoycherian.railpulse.ui.theme.RailPulseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RailPulseTheme { RailPulseApp() } }
    }
}
