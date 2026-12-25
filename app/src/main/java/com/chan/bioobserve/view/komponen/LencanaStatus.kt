package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/** Label berwarna untuk status validasi: menunggu, valid, atau ditolak. */
@Composable
fun LencanaStatus(status: String, modifier: Modifier = Modifier) {
    val warna = when (status) {
        "valid" -> Color(0xFF2E7D32)
        "ditolak" -> Color(0xFFC62828)
        else -> Color(0xFFEF6C00)
    }
    Text(
        text = status.replaceFirstChar { it.uppercase() },
        color = Color.White,
        style = MaterialTheme.typography.labelMedium,
        modifier = modifier
            .background(warna, RoundedCornerShape(12.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}
