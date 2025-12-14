package com.example.myapplication.quiz

object QuizStore {
    // Almacén temporal en memoria para pasar datos entre actividades como fallback
    var lastPreguntas: ArrayList<QuizQuestion>? = null
    var lastRespuestas: ArrayList<Int>? = null

    fun clear() {
        lastPreguntas = null
        lastRespuestas = null
    }
}

