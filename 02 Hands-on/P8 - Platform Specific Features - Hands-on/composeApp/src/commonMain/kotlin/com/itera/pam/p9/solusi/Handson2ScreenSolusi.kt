package com.itera.pam.p9.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission

@Composable
fun Handson2ScreenSolusi() {
    var izin by remember { mutableStateOf(hasCameraPermission()) }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")
        if (izin) {
            Text("Status izin kamera: DIBERIKAN")
        } else {
            Text("Status izin kamera: DITOLAK. Laporan tetap bisa dikirim tanpa foto.")
        }
        Button(onClick = { izin = hasCameraPermission() }) {
            Text("Simulasikan Minta Izin")
        }
    }
}

