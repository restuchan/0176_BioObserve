package com.chan.bioobserve.view.komponen

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.chan.bioobserve.util.tampilTanggal
import java.util.Calendar

/** Pemilih tanggal (maksimal hari ini). Nilai berformat YYYY-MM-DD. */
@Composable
fun FieldTanggal(label: String, nilai: String, onPilih: (String) -> Unit, error: String? = null) {
    val konteks = LocalContext.current
    Column(modifier = Modifier.fillMaxWidth()) {
        OutlinedButton(
            onClick = {
                val kal = Calendar.getInstance()
                val bagian = nilai.split("-")
                if (bagian.size == 3) {
                    kal.set(bagian[0].toIntOrNull() ?: kal.get(Calendar.YEAR), (bagian[1].toIntOrNull() ?: 1) - 1, bagian[2].toIntOrNull() ?: 1)
                }
                val dialog = DatePickerDialog(
                    konteks,
                    { _, tahun, bulan, hari -> onPilih("%04d-%02d-%02d".format(tahun, bulan + 1, hari)) },
                    kal.get(Calendar.YEAR), kal.get(Calendar.MONTH), kal.get(Calendar.DAY_OF_MONTH)
                )
                dialog.datePicker.maxDate = System.currentTimeMillis()
                dialog.show()
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("$label: ${tampilTanggal(nilai)}") }
        if (error != null) Text(error, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
    }
}
