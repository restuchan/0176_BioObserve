package com.chan.bioobserve

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.chan.bioobserve.view.controlNavigasi.AppNavHost
import com.chan.bioobserve.ui.theme.BioObserveTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BioObserveTheme {
                AppNavHost()
            }
        }
    }
}
