package com.chan.bioobserve.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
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
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("BioObserve", style = MaterialTheme.typography.headlineLarge)
        Text("Catat dan pantau keanekaragaman hayati", style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(24.dp))
        CircularProgressIndicator()
    }
}
