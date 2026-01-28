package com.example.recu_pmdm_sofia

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class MyViewModel(): ViewModel() {

    private val TAG_LOG = "miDebug"
    var _numbers = mutableStateOf(0)

    // estado do texto e cronómetro
    val estado_actual = MutableStateFlow(EstadosBotons.INICIO.nome_gal)
    var tempo_agarda = MutableStateFlow(0)
    var crono_job: Job? = null

    init {
        Log.d(TAG_LOG, "Inicializamos ViewModel")
    }

    // inicia o contador de segundos
    fun iniciarCrono() {
        crono_job?.cancel()
        tempo_agarda.value = 0
        crono_job = viewModelScope.launch {
            while (true) {
                delay(1000)
                tempo_agarda.value++
                Log.d(TAG_LOG, "Segundos: ${tempo_agarda.value}")
            }
        }
    }

    // para o contador e mostra logcat
    fun pararCrono() {
        Log.d(TAG_LOG, "Tempo total entre botóns: ${tempo_agarda.value} segundos")
        crono_job?.cancel()
    }

    // corutina estados auxiliares con lambdas
    fun estadosAuxiliares(msg: String = "") {
        val texto_proba = "Proba"
        viewModelScope.launch {
            EstadosAuxiliares.entries.forEach { estado_aux ->
                val resultado_num = estado_aux.conta(msg, texto_proba)
                Log.d(TAG_LOG, "estado (corutina): ${estado_aux.txt}")
                Log.d(TAG_LOG, "mensaje (corutina): $resultado_num")
                delay(1500)
            }
        }
    }

    fun crearRandom() {
        _numbers.value = (0..3).random()
        Log.d(TAG_LOG, "creamos random ${_numbers.value}")
        actualizarNumero(_numbers.value)
        iniciarCrono() // inicia contador ao empezar
    }

    fun actualizarNumero(numero: Int) {
        Log.d(TAG_LOG, "actualizamos numero en Datos")
        Datos.numero = numero
    }

    fun cambiarTextoEstado(pos: Int) {
        estado_actual.value = when(pos) {
            0 -> EstadosBotons.ESTADO_ROXO.nome_gal
            1 -> EstadosBotons.ESTADO_VERDE.nome_gal
            2 -> EstadosBotons.ESTADO_AZUL.nome_gal
            3 -> EstadosBotons.ESTADO_AMARELO.nome_gal
            else -> EstadosBotons.INICIO.nome_gal
        }
    }

    fun comprobar(ordinal: Int): Boolean {
        Log.d(TAG_LOG, "comprobamos")

        pararCrono() // para crono
        cambiarTextoEstado(ordinal) // cambia texto IU
        estadosAuxiliares(Colores.entries[ordinal].txt) // lanza lambdas auxiliares

        val retorno = if (ordinal == Datos.numero) {
            Log.d(TAG_LOG, "es correcto")
            true
        } else {
            Log.d(TAG_LOG, "no es correcto")
            false
        }

        iniciarCrono() // reinicia crono para o seguinte
        return retorno
    }
}