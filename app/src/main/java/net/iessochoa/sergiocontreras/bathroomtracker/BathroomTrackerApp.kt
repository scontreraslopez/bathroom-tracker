package net.iessochoa.sergiocontreras.bathroomtracker

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import net.iessochoa.sergiocontreras.bathroomtracker.ui.theme.BathroomTrackerTheme

@Composable
fun BathroomTrackerApp(

) {
    BathroomTrackerTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Text(
                text = "Hello, Bathroom Tracker!",
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}