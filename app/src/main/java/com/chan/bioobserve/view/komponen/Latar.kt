package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.chan.bioobserve.R
import com.chan.bioobserve.ui.theme.HijauGelapBaru
import com.chan.bioobserve.ui.theme.HijauMuda
import com.chan.bioobserve.ui.theme.HijauTua
import com.chan.bioobserve.ui.theme.Lime
import com.chan.bioobserve.ui.theme.LokalDesainBaru

/** Gradien hijau yang dipakai oleh komponen lama. */
val GradienHijau: Brush = Brush.verticalGradient(listOf(HijauTua, HijauMuda))

/** Logo sederhana lama, dipertahankan agar pemanggil di luar redesign tetap kompatibel. */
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

/** Header khusus Beranda dan Dashboard dengan foto hutan, lapisan gelap, sapaan, dan angka utama. */
@Composable
fun HeaderBeranda(
    nama: String,
    labelAngka: String,
    nilai: Int,
    teksTombol: String,
    onTombol: () -> Unit,
    modifier: Modifier = Modifier,
    judul: String = "BioObserve"
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 320.dp)
            .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp))
    ) {
        Image(
            painter = painterResource(R.drawable.bioobserve_splash_forest),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(320.dp),
            contentScale = androidx.compose.ui.layout.ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xE6102C1C),
                            Color(0xD912301F),
                            Color(0xF0143524)
                        )
                    )
                )
        )
        Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    judul,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier.size(36.dp).clip(RoundedCornerShape(11.dp)).background(Lime),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_bioobserve_leaf),
                        contentDescription = "BioObserve",
                        tint = Color.Unspecified,
                        modifier = Modifier.size(25.dp)
                    )
                }
            }
            Text(
                "Halo, $nama",
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFFC9D8CD),
                modifier = Modifier.padding(top = 16.dp, bottom = 16.dp)
            )
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xE51D4934)),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(labelAngka, style = MaterialTheme.typography.bodyLarge, color = Color.White)
                    Text(
                        nilai.toString(),
                        style = MaterialTheme.typography.displayLarge,
                        color = Lime,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(8.dp))
                    Button(
                        onClick = onTombol,
                        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Lime, contentColor = HijauGelapBaru)
                    ) {
                        Text(teksTombol, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

/** Header berwarna hijau untuk pemakaian kartu dekoratif lain. */
@Composable
fun HeaderGradien(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .background(HijauGelapBaru, RoundedCornerShape(24.dp))
            .padding(20.dp),
        content = content
    )
}

/** Kartu putih untuk mengelompokkan isian atau informasi. */
@Composable
fun KartuBagian(
    modifier: Modifier = Modifier,
    judul: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val baru = LokalDesainBaru.current
    Card(
        shape = if (baru) RoundedCornerShape(24.dp) else CardDefaults.shape,
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = if (baru) 2.dp else 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (judul != null) {
                Text(
                    judul,
                    style = if (baru) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleMedium,
                    color = if (baru) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.primary
                )
            }
            content()
        }
    }
}

/** Judul bagian pada layar. */
@Composable
fun JudulBagian(teks: String, modifier: Modifier = Modifier) {
    val baru = LokalDesainBaru.current
    Text(
        teks,
        style = MaterialTheme.typography.titleMedium,
        color = if (baru) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.primary,
        modifier = modifier.padding(top = 16.dp, bottom = 8.dp)
    )
}
