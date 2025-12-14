package com.example.myapplication.quiz

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class QuizQuestion(
    val pregunta: String,
    val opciones: List<String>,
    val respuestaCorrecta: Int
) : Parcelable
