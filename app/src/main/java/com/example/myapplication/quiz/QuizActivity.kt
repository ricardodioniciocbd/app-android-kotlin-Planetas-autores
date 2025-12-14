package com.example.myapplication.quiz

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R

class QuizActivity : AppCompatActivity() {

    private lateinit var tvPregunta: TextView
    private lateinit var contenedorOpciones: LinearLayout
    private lateinit var btnSiguiente: Button
    private lateinit var barraProgreso: ProgressBar

    private var preguntas: List<QuizQuestion> = emptyList()
    private var indiceActual = 0
    private var puntaje = 0
    private var tipoQuiz = "mixto"

    private val respuestasUsuario = mutableListOf<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        tvPregunta = findViewById(R.id.tvPregunta)
        contenedorOpciones = findViewById(R.id.contenedorOpciones)
        btnSiguiente = findViewById(R.id.btnSiguiente)
        barraProgreso = findViewById(R.id.progresoQuiz)

        tipoQuiz = intent.getStringExtra("tipoQuiz") ?: "mixto"

        // Cambiar COLOR del botón siguiente
        when (tipoQuiz) {
            "planetas" -> btnSiguiente.setBackgroundColor(getColor(R.color.colorQuizPlanetas))
            "autores" -> btnSiguiente.setBackgroundColor(getColor(R.color.colorQuizAutores))
            else -> btnSiguiente.setBackgroundColor(getColor(R.color.colorQuizMixto))
        }

        // ⭐ CAMBIAR COLOR DE LA BARRA DE PROGRESO
        when (tipoQuiz) {
            "planetas" -> barraProgreso.progressDrawable =
                getDrawable(R.drawable.quiz_progress_planetas)

            "autores" -> barraProgreso.progressDrawable =
                getDrawable(R.drawable.quiz_progress_mixto)

            else -> barraProgreso.progressDrawable =
                getDrawable(R.drawable.quiz_progress_autores)
        }

        // Obtener preguntas
        preguntas = when (tipoQuiz) {
            "planetas" -> QuizData.preguntasPlanetas.shuffled().take(5)
            "autores" -> QuizData.preguntasAutores.shuffled().take(5)
            else -> QuizData.obtenerMixto()
        }

        barraProgreso.max = preguntas.size

        mostrarPregunta()

        btnSiguiente.setOnClickListener { manejarRespuesta() }
    }

    private fun mostrarPregunta() {
        val preguntaActual = preguntas[indiceActual]

        tvPregunta.text = preguntaActual.pregunta
        contenedorOpciones.removeAllViews()

        preguntaActual.opciones.forEachIndexed { index, opcion ->
            val radio = RadioButton(this).apply {
                text = opcion
                textSize = 18f
                setTextColor(resources.getColor(android.R.color.white, null))
                id = View.generateViewId()
            }

            radio.setOnClickListener { bloquearOpciones(radio) }

            contenedorOpciones.addView(radio)
        }
    }

    private fun bloquearOpciones(seleccionado: RadioButton) {
        for (i in 0 until contenedorOpciones.childCount) {
            val rb = contenedorOpciones.getChildAt(i) as RadioButton
            rb.isEnabled = (rb == seleccionado)
            if (rb == seleccionado) rb.isChecked = true
        }
    }

    private fun manejarRespuesta() {
        val seleccion = obtenerSeleccion()

        if (seleccion == -1) {
            Toast.makeText(this, "Selecciona una opción", Toast.LENGTH_SHORT).show()
            return
        }

        respuestasUsuario.add(seleccion)

        if (seleccion == preguntas[indiceActual].respuestaCorrecta) puntaje++

        indiceActual++
        barraProgreso.progress = indiceActual

        if (indiceActual < preguntas.size) {
            mostrarPregunta()
        } else {
            irAResultadoFinal()
        }
    }

    private fun obtenerSeleccion(): Int {
        for (i in 0 until contenedorOpciones.childCount) {
            val view = contenedorOpciones.getChildAt(i)
            if (view is RadioButton && view.isChecked) return i
        }
        return -1
    }

    private fun irAResultadoFinal() {
        val intent = Intent(this, ResultadoActivity::class.java)
        intent.putExtra("puntaje", puntaje)
        intent.putExtra("total", preguntas.size)

        intent.putIntegerArrayListExtra("respuestasUsuario", ArrayList(respuestasUsuario))
        intent.putParcelableArrayListExtra("preguntas", ArrayList(preguntas))

        startActivity(intent)
        finish()
    }
}
