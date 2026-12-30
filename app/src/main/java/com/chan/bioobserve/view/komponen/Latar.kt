package com.chan.bioobserve.view.komponen

import com.chan.bioobserve.ui.theme.LokalDesainBaru
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chan.bioobserve.ui.theme.HijauMuda
import com.chan.bioobserve.ui.theme.HijauTua
import com.chan.bioobserve.ui.theme.HijauUtama

/** Gradien hijau yang dipakai pada header dan latar splash. */
val GradienHijau: Brush = Brush.verticalGradient(listOf(HijauTua, HijauUtama, HijauMuda))

/** Logo sederhana BioObserve: lingkaran dengan inisial BO. */
@Composable
fun LogoBio(modifier: Modifier = Modifier, ukuran: Dp = 72.dp) {
    Box(
        modifier = modifier
            .size(ukuran)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.2f))
            .border(2.dp, Color.White, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text("BO", color = Color.White, fontWeight = FontWeight.Bold, fontSize = (ukuran.value / 2.6f).sp)
    }
}

/** Header berlatar gradien hijau dengan sudut bawah membulat. */
@Composable
fun HeaderGradien(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .background(Color(0xFF143524), RoundedCornerShape(22.dp))
            .padding(20.dp),
        content = content
    )
}

/** Kartu putih untuk mengelompokkan isian atau informasi, dengan judul bagian opsional. */
@Composable
fun KartuBagian(
    modifier: Modifier = Modifier,
    judul: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        shape = if (LokalDesainBaru.current) RoundedCornerShape(16.dp) else CardDefaults.shape,
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = if (LokalDesainBaru.current) 0.dp else 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            if (judul != null) {
                Text(judul, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            }
            content()
        }
    }
}

/** Judul bagian pada layar (contoh: "Menu cepat"). */
@Composable
fun JudulBagian(teks: String, modifier: Modifier = Modifier) {
    Text(
        teks,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.primary,
        modifier = modifier.padding(top = 16.dp, bottom = 8.dp)
    )
}
