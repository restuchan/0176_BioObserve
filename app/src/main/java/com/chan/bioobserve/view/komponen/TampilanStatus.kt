package com.chan.bioobserve.view.komponen

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.chan.bioobserve.R
import com.chan.bioobserve.ui.theme.HijauLembut
import com.chan.bioobserve.ui.theme.LokalDesainBaru

@Composable
fun Memuat(modifier: Modifier = Modifier) {
    Box(modifier = modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

/** Skeleton daftar: lima kartu 96dp dengan kotak foto 80dp dan tiga garis teks. */
@Composable
fun MemuatDaftar(modifier: Modifier = Modifier) {
    val transisi = rememberInfiniteTransition(label = "denyut-skeleton")
    val alpha by transisi.animateFloat(
        initialValue = 0.55f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(animation = tween(900), repeatMode = RepeatMode.Reverse),
        label = "alpha-skeleton"
    )
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(5) {
            Surface(
                modifier = Modifier.fillMaxWidth().height(96.dp),
                shape = RoundedCornerShape(20.dp),
                color = HijauLembut.copy(alpha = alpha)
            ) {
                Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(80.dp).clip(RoundedCornerShape(14.dp)).background(Color.White.copy(alpha = 0.45f)))
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(Modifier.fillMaxWidth(0.72f).height(10.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.8f)))
                        Box(Modifier.fillMaxWidth(0.94f).height(8.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.65f)))
                        Box(Modifier.fillMaxWidth(0.52f).height(8.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.65f)))
                    }
                }
            }
        }
    }
}

/** Tampilan data kosong dengan ikon daun. Pesan tetap berasal dari pemanggil seperti sebelumnya. */
@Composable
fun PesanKosong(teks: String, modifier: Modifier = Modifier) {
    val baru = LokalDesainBaru.current
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (baru) {
            Box(
                modifier = Modifier.size(76.dp).clip(CircleShape).background(HijauLembut),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_bioobserve_leaf),
                    contentDescription = null,
                    modifier = Modifier.size(34.dp)
                )
            }
        } else {
            Text("ⓘ", color = MaterialTheme.colorScheme.outline, style = MaterialTheme.typography.headlineLarge)
        }
        Text(
            teks,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 12.dp)
        )
    }
}

@Composable
fun PesanGalat(teks: String, onUlang: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(teks, textAlign = TextAlign.Center)
        Button(onClick = onUlang, modifier = Modifier.padding(top = 12.dp)) { Text("Coba lagi") }
    }
}

/** Tombol untuk memuat halaman berikutnya pada daftar berpaginasi. */
@Composable
fun TombolMuatLagi(tampil: Boolean, memuat: Boolean, onClick: () -> Unit) {
    if (!tampil) return
    if (memuat) {
        Memuat()
    } else {
        OutlinedButton(onClick = onClick, modifier = Modifier.fillMaxWidth().padding(8.dp)) { Text("Muat lebih banyak") }
    }
}
