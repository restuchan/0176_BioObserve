package com.chan.bioobserve.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.chan.bioobserve.R
import com.chan.bioobserve.viewmodel.PenyediaViewModel
import com.chan.bioobserve.viewmodel.SplashViewModel

@Composable
fun HalamanSplash(
    onSudahLogin: (peran: String) -> Unit,
    onBelumLogin: () -> Unit,
    viewModel: SplashViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    LaunchedEffect(Unit) { viewModel.periksaSesi(onSudahLogin, onBelumLogin) }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF082B1D))) {
        Image(
            painter = painterResource(R.drawable.bioobserve_splash_forest),
            contentDescription = "Latar hutan BioObserve",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier.fillMaxSize().background(
                Brush.verticalGradient(
                    0f to Color(0x55051F16),
                    0.48f to Color(0x22051F16),
                    1f to Color(0x99051F16)
                )
            )
        )
        Column(
            modifier = Modifier.fillMaxWidth().align(Alignment.Center).padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(104.dp).clip(RoundedCornerShape(28.dp)).background(Color(0xFFB7F36B)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_bioobserve_leaf),
                    contentDescription = "Logo BioObserve",
                    modifier = Modifier.size(70.dp)
                )
            }
            Spacer(Modifier.height(18.dp))
            Text(
                "BioObserve",
                color = Color.White,
                fontSize = 36.sp,
                lineHeight = 40.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(10.dp))
            Text(
                "Catat dan pantau\nkeanekaragaman hayati",
                color = Color.White,
                fontSize = 15.sp,
                lineHeight = 21.sp,
                textAlign = TextAlign.Center
            )
        }
        CircularProgressIndicator(
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 34.dp).size(22.dp),
            color = Color(0xFFB7F36B),
            strokeWidth = 2.dp
        )
    }
}
