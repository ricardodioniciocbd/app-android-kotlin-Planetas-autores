package com.example.myapplication.quiz

object QuizData {

    // ★ LISTA DE PREGUNTAS DE PLANETAS
    val preguntasPlanetas = listOf(
        QuizQuestion(
            "¿Cuál es el planeta más cercano al Sol?",
            arrayListOf("Mercurio", "Venus", "Marte"),
            0
        ),
        QuizQuestion(
            "¿Qué planeta es el más caliente del Sistema Solar?",
            arrayListOf("Venus", "Mercurio", "Júpiter"),
            0
        ),
        QuizQuestion(
            "¿Qué planeta es el único que alberga vida?",
            arrayListOf("Tierra", "Venus", "Neptuno"),
            0
        ),
        QuizQuestion(
            "¿Qué planeta es conocido como el planeta rojo?",
            arrayListOf("Saturno", "Marte", "Mercurio"),
            1
        ),
        QuizQuestion(
            "¿Cuál es el planeta más grande?",
            arrayListOf("Júpiter", "Saturno", "Urano"),
            0
        )
    )

    // ★ LISTA DE PREGUNTAS DE AUTORES
    val preguntasAutores = listOf(
        QuizQuestion(
            "¿Quién descubrió Neptuno en 1846?",
            arrayListOf("Johann Galle", "Newton", "Galileo"),
            0
        ),
        QuizQuestion(
            "¿Quién formuló las leyes del movimiento planetario?",
            arrayListOf("Kepler", "Copérnico", "Newton"),
            0
        ),
        QuizQuestion(
            "¿Quién propuso el modelo heliocéntrico?",
            arrayListOf("Copérnico", "Galileo", "Kepler"),
            0
        ),
        QuizQuestion(
            "¿Quién planteó la ley de gravitación universal?",
            arrayListOf("Newton", "Galle", "Aristóteles"),
            0
        ),
        QuizQuestion(
            "¿Quién mejoró el telescopio y apoyó el heliocentrismo?",
            arrayListOf("Galileo", "Kepler", "Copérnico"),
            0
        )
    )

    // ★ MIXTO
    fun obtenerMixto(): List<QuizQuestion> {
        val combinadas = preguntasPlanetas + preguntasAutores
        return combinadas.shuffled().take(5)
    }
}
