package com.example.recu_pmdm_sofia

import androidx.compose.ui.graphics.Color

/**
 * Clase para almacenar los datos del juego
 */
object Datos {
    var numero = 0
}

/**
 * Colores utilizadoss
 */

enum class Colores(val color: Color, val txt: String) {
    CLASE_ROJO(color = Color.Red, txt = "roxo"),
    CLASE_VERDE(color = Color.Green, txt = "verde"),
    CLASE_AZUL(color = Color.Blue, txt = "azul"),
    CLASE_AMARILLO(color = Color.Yellow, txt = "melo"),
    CLASE_START(color = Color.LightGray, txt = "Start")
}

// novos estados para os botóns
enum class EstadosBotons(val nome_gal: String) {
    INICIO("Agardando..."),
    ESTADO_ROXO("Botón ROXO premido"),
    ESTADO_VERDE("Botón VERDE premido"),
    ESTADO_AZUL("Botón AZUL premido"),
    ESTADO_AMARELO("Botón AMARELO premido")
}