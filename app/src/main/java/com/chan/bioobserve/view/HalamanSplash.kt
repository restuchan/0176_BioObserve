package com.chan.bioobserve.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.view.komponen.GradienHijau
import com.chan.bioobserve.view.komponen.LogoBio
import com.chan.bioobserve.viewmodel.PenyediaViewModel
import com.chan.bioobserve.viewmodel.SplashViewModel

@Composable
fun HalamanSplash(
    onSudahLogin: (peran: String) -> Unit,
    onBelumLogin: () -> Unit,
    viewModel: SplashViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    LaunchedEffect(Unit) { viewModel.periksaSesi(onSudahLogin, onBelumLogin) }
    Column(
        modifier = Modifier.fillMaxSize().background(GradienHijau),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LogoBio(ukuran = 96.dp)
        Spacer(Modifier.height(16.dp))
        Text("BioObserve", style = MaterialTheme.typography.headlineLarge, color = Color.White, fontWeight = FontWeight.Bold)
        Text("Catat dan pantau keanekaragaman hayati", style = MaterialTheme.typography.bodyMedium, color = Color.White)
        Spacer(Modifier.height(32.dp))
        CircularProgressIndicator(color = Color.White)
    }
}
