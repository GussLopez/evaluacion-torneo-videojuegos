package com.example.variables

/**
 * Project: Variables
 * From: com.example.variables
 * Created by: gusta
 * On: 23/06/2026
 * All rights reserved: 2026
 */

val participantes = mutableListOf<String>()
val puntosParticipante = mutableListOf<String>()
val puntos = mutableListOf<Int>()

fun main() {
    var accionMenu: Int
    var isActive = true

    do {
        mostrarMenu()
        accionMenu = readln().toInt()

        if (accionMenu == 1) {
            registrarParticipante()
        } else if (accionMenu == 2) {
            registrarPuntos()
        } else if (accionMenu == 3) {
            consultarParticipante()
        } else if (accionMenu == 4) {
            estadisticasDelTorneo()
        } else if (accionMenu == 5) {
            println("Saliendo....")
            isActive = false
        } else if (accionMenu == 6) {
            valorAdicional()
        }

    } while (isActive)
}


fun mostrarMenu() {
    println("""
        ===== TORNEO DE VIDEOJUEGOS =====

        1. Registrar participante
        2. Registrar puntos
        3. Consultar participante
        4. Mostrar estadisticas del torneo
        5. Salir
        6. Valor adicional

        Seleccione una opción:
    """.trimIndent())
}

fun registrarParticipante() {
    println("====== REGISTRA UN PARTICIPANTE =======")
    println("Ingresa el nombre del participante")
    val nombreParticipante = readln()
    if (nombreParticipante.trim() == "") {
        println("No se permiten nombres vacios")
        return
    }
    if (nombreParticipante.lowercase() in vendedores) {
        println("Este participante ya existe")
        return
    }
    println("Vendedor Registrado")
    participantes.add(nombreParticipante.lowercase())
    puntos.add(0)
    println("PARTICIPANTES: $participantes")
    println("PUNTOS: $puntos")
}

fun registrarPuntos() {
    println("====== REGISTRA PUNTOS =======")
    if (participantes.isEmpty()) {
        println("No hay participantes registrados")
        return
    }
    println("--- Participantes ---")
    println(participantes)
    println("Selecciona un participante por su nombre")
    val participanteSeleccionado = readln()
    val indiceParticipante = participantes.indexOf(participanteSeleccionado)
    if (existeParticipante(participanteSeleccionado)) {
        println("Ingresa los puntos del participante")
        while (true) {
            val puntosAgregados = readln().toInt()
            if (puntosAgregados <= 0) {
                println("Los puntos no pueden ser negativos")
                continue
            } else {
                puntos[indiceParticipante] += puntosAgregados
                puntosParticipante.add(participanteSeleccionado)
                println("${participantes[indiceParticipante]}: ${puntos[indiceParticipante]} Puntos")
                return
            }
        }
    } else {
        println("Este participante no existe")
    }

}

fun consultarParticipante() {
    println("====== CONSULTAR PUNTOS ======")
    if (participantes.isEmpty()) {
        println("No hay participantes registrados")
        return
    }
    println("--- Participantes ---")
    println(participantes)
    println("Selecciona un participante por su nombre")
    val participanteSeleccionado = readln()
    val indiceParticipante = participantes.indexOf(participanteSeleccionado)

    if (existeParticipante(participanteSeleccionado)) {
        println("--- Estadisticas del Participante ---")
        println("Nombre: $participanteSeleccionado")
        println("Puntos: ${puntos[indiceParticipante]}")
        println("Categoria: ${obtenerCategoria(puntos[indiceParticipante])}")
    } else {
        println("Este participante no existe")
    }

}

fun estadisticasDelTorneo() {
    if (participantes.isEmpty()) {
        println("No hay participantes registrados")
        return
    }
    var participanteMayor = ""
    var totalMayor = 0
    var participanteMenor = ""
    var totalMenor = 0

    var cLeyenda = 0
    var cExperto = 0
    var cCompetidor = 0
    var cNovato = 0

    for (p in participantes) {
        var totalPuntosParticipante = 0
        for (j in puntosParticipante.indices) {
            if (puntosParticipante[j] == p) {
                totalPuntosParticipante += puntos[j]
            }
        }

        when {
            totalPuntosParticipante >= 1000 -> cLeyenda++
            totalPuntosParticipante in 500..999 -> cExperto++
            totalPuntosParticipante in 200..499 -> cCompetidor++
            else -> cNovato++
        }

        if (totalPuntosParticipante > totalMayor) {
            totalMayor = totalPuntosParticipante
            participanteMayor = p
        }
        if (totalPuntosParticipante < totalMenor) {
            totalMenor = totalPuntosParticipante
            participanteMenor = p
        }
    }
    println("""
        ====== ESTADISTICAS DEL TORNEO ======
        
        Participantes totales: ${participantes.size}
        Total de puntos acumulados: ${puntos.sum()}
        Promedio de puntos: ${puntos.average()}
        
        Participante con mas puntos:
        - Nombre: $participanteMayor
        - Puntos: $totalMayor
        
        Participante con menos puntos: 
        - Nombre: $participanteMenor
        - Puntos: $totalMenor
        
        --- Conteo por cateogiras ---
        Leyenda: $cLeyenda
        Experto: $cExperto
        Competidor: $cCompetidor
        Novato: $cNovato
        
    """.trimIndent())
}

fun existeParticipante(nombre: String): Boolean {
    return participantes.indexOf(nombre) >= 0
}

fun obtenerCategoria(puntosObtenidos: Int): String {
    when (puntosObtenidos) {
        in 1000..Int.MAX_VALUE -> return "Leyenda"
        in 500..999 -> return "Experto"
        in 200..499 -> return "Competidor"
        else -> return "Novato"
    }
}

fun valorAdicional() {
    if (participantes.isEmpty()) {
        println("No hay participantes registrados")
        return
    }

    for (i in participantes.indices) {
        if (puntos[i] > puntos.average()) {
            println("""
                El participante: ${participantes[i]}
                Tiene puntos mayor al promedio: ${puntos[i]}
                
                Promedio: ${puntos.average()}
            """.trimIndent())
        }
    }
}
