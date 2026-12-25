package com.chan.bioobserve

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.chan.bioobserve.ui.theme.BioObserveTheme
import com.chan.bioobserve.view.controlNavigasi.PetaNavigasi

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BioObserveTheme {
                PetaNavigasi()
            }
        }
    }
}
