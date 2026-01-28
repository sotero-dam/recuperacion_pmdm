package com.example.recu_pmdm_sofia

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun IU(miViewModel: MyViewModel) {
    val texto_gal by miViewModel.estado_actual.collectAsState()
    val segs by miViewModel.tempo_agarda.collectAsState()

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        // Cadros de texto novos
        Text(text = texto_gal, fontSize = 20.sp)
        Text(text = "Segundos: $segs s", fontSize = 16.sp)

        Spacer(modifier = Modifier.size(20.dp))

        Boton(miViewModel, Colores.CLASE_ROJO)
        Boton(miViewModel, Colores.CLASE_VERDE)
        Boton(miViewModel, Colores.CLASE_AZUL)
        Boton(miViewModel, Colores.CLASE_AMARILLO)
        Boton_Start(miViewModel, Colores.CLASE_START)
    }
}

@Composable
fun Boton(miViewModel: MyViewModel, enum_color: Colores) {
    val TAG_LOG = "miDebug"
    Spacer(modifier = Modifier.size(10.dp))
    Button(
        colors = ButtonDefaults.buttonColors(enum_color.color),
        onClick = {
            Log.d(TAG_LOG, "Dentro del boton: ${enum_color.ordinal}")
            miViewModel.comprobar(enum_color.ordinal)
        },
        modifier = Modifier.size(80.dp, 40.dp)
    ) {
        Text(text = enum_color.txt, fontSize = 10.sp)
    }
}

@Composable
fun Boton_Start(miViewModel: MyViewModel, enum_color: Colores) {
    val TAG_LOG = "miDebug"
    Spacer(modifier = Modifier.size(40.dp))
    Button(
        colors = ButtonDefaults.buttonColors(enum_color.color),
        onClick = {
            Log.d(TAG_LOG, "Dentro del Start")
            miViewModel.crearRandom()
        },
        modifier = Modifier.size(100.dp, 40.dp)
    ) {
        Text(text = enum_color.txt, fontSize = 10.sp)
    }
}