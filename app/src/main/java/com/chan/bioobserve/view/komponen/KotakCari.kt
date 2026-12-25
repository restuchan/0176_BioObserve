package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction

/** Kolom pencarian; pencarian dijalankan saat tombol Search pada keyboard ditekan. */
@Composable
fun KotakCari(
    nilai: String,
    onNilaiChange: (String) -> Unit,
    onCari: () -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Cari..."
) {
    OutlinedTextField(
        value = nilai,
        onValueChange = onNilaiChange,
        placeholder = { Text(placeholder) },
        singleLine = true,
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
