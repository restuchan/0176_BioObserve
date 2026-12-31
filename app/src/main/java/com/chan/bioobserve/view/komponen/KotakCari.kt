package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.chan.bioobserve.ui.theme.LatarIsianBaru
import com.chan.bioobserve.ui.theme.LokalDesainBaru

/** Kolom pencarian. Saat redesign, latarnya putih dan sudutnya 16dp. */
@Composable
fun KotakCari(
    nilai: String,
    onNilaiChange: (String) -> Unit,
    onCari: () -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Cari..."
) {
    val baru = LokalDesainBaru.current
    OutlinedTextField(
        value = nilai,
        onValueChange = onNilaiChange,
        placeholder = { Text(placeholder) },
        singleLine = true,
        colors = if (baru) {
            OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                focusedLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedBorderColor = Color.Transparent
            )
        },
        shape = RoundedCornerShape(if (baru) 16.dp else 28.dp),
        modifier = modifier.fillMaxWidth(),
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        trailingIcon = {
            if (nilai.isNotEmpty()) {
                IconButton(onClick = { onNilaiChange(""); onCari() }) {
                    Icon(Icons.Default.Close, contentDescription = "Hapus pencarian")
                }
            }
        },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onCari() })
    )
}
