package id.ac.itera.laporkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import data.DriverFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            LaporKampusApp(
                driverFactory = DriverFactory(applicationContext)
            )
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    LaporKampusApp(
        driverFactory = DriverFactory(LocalContext.current)
    )
}