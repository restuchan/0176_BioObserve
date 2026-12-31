package com.chan.bioobserve.view.komponen

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.chan.bioobserve.ui.theme.LatarIsianBaru
import com.chan.bioobserve.ui.theme.LokalDesainBaru

/** Kolom isian. Gaya redesign hanya berlaku pada layar yang memakai TemaBaru. */
@Composable
fun FormField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    error: String?,
    modifier: Modifier = Modifier.fillMaxWidth(),
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false,
    singleLine: Boolean = true,
    minLines: Int = 1,
    ikon: ImageVector? = null
) {
    var terlihat by remember { mutableStateOf(false) }
    val baru = LokalDesainBaru.current
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        isError = error != null,
        supportingText = { if (error != null) Text(error) },
        singleLine = singleLine,
        minLines = minLines,
        shape = if (baru) RoundedCornerShape(16.dp) else MaterialTheme.shapes.medium,
        modifier = modifier,
        colors = if (baru) {
            OutlinedTextFieldDefaults.colors(
                focusedContainerColor = LatarIsianBaru,
                unfocusedContainerColor = LatarIsianBaru,
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                errorBorderColor = MaterialTheme.colorScheme.error,
                cursorColor = MaterialTheme.colorScheme.primary
            )
        } else {
            // Pertahankan warna bawaan agar Login/Register tidak ikut berubah.
            OutlinedTextFieldDefaults.colors()
        },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        visualTransformation = if (isPassword && !terlihat) PasswordVisualTransformation() else VisualTransformation.None,
        leadingIcon = if (ikon != null) {
            { Icon(ikon, contentDescription = null) }
        } else null,
        trailingIcon = if (isPassword) {
            { TextButton(onClick = { terlihat = !terlihat }) { Text(if (terlihat) "Sembunyikan" else "Lihat") } }
        } else null
    )
}
