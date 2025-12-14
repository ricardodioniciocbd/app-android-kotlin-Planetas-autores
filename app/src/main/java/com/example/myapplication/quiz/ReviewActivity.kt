package com.example.myapplication.quiz

import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.addCallback
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R
import org.json.JSONArray

class ReviewActivity : AppCompatActivity() {

    private val TAG = "ReviewActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_review)

        var preguntas = intent.getParcelableArrayListExtra<QuizQuestion>("preguntas") ?: arrayListOf()
        var respuestasUsuario = intent.getIntegerArrayListExtra("respuestasUsuario") ?: arrayListOf()

        val contenedor = findViewById<LinearLayout>(R.id.contenedorReview)

        // Mensaje de depuración eliminados para no mostrarlos al usuario
        Log.d(TAG, "Review (before fallback): preguntas=${preguntas.size}, respuestas=${respuestasUsuario.size}")

        // Fallback: si la lista parcelable está vacía, intentar parsear preguntas_json
        if (preguntas.isEmpty()) {
            val jsonStr = intent.getStringExtra("preguntas_json")
            if (!jsonStr.isNullOrEmpty()) {
                try {
                    val arr = JSONArray(jsonStr)
                    val reconstruidas = arrayListOf<QuizQuestion>()
                    for (i in 0 until arr.length()) {
                        val obj = arr.getJSONObject(i)
                        val pregunta = obj.getString("pregunta")
                        val opcionesArr = obj.getJSONArray("opciones")
                        val opciones = mutableListOf<String>()
                        for (j in 0 until opcionesArr.length()) opciones.add(opcionesArr.getString(j))
                        val respuestaCorrecta = obj.getInt("respuestaCorrecta")
                        reconstruidas.add(QuizQuestion(pregunta, opciones, respuestaCorrecta))
                    }
                    preguntas = ArrayList(reconstruidas)
                    Log.d(TAG, "Review: parseado preguntas_json, ahora preguntas=${preguntas.size}")
                } catch (e: Exception) {
                    Log.e(TAG, "Error parseando preguntas_json", e)
                    Toast.makeText(this, "Error parseando preguntas JSON: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }

        // Si aún no hay preguntas, intentar recuperar de QuizStore (fallback final)
        if (preguntas.isEmpty() && QuizStore.lastPreguntas != null && QuizStore.lastRespuestas != null) {
            val lp = QuizStore.lastPreguntas
            val lr = QuizStore.lastRespuestas
            if (lp != null && lr != null && lp.size == lr.size) {
                preguntas = ArrayList(lp)
                respuestasUsuario = ArrayList(lr)
                Log.d(TAG, "Review: cargado desde QuizStore, preguntas=${preguntas.size}")
                // Limpiar el store para evitar retener memoria innecesaria
                QuizStore.clear()
            } else {
                Log.w(TAG, "QuizStore no contiene datos válidos: lp=${lp?.size}, lr=${lr?.size}")
            }
        }

        // Actualizamos el debug final (solo en logs)
        Log.d(TAG, "Review (final): preguntas=${preguntas.size}, respuestas=${respuestasUsuario.size}")

        if (preguntas.isEmpty() || respuestasUsuario.isEmpty() || preguntas.size != respuestasUsuario.size) {
            // Mensaje útil para el usuario en caso de error
            Toast.makeText(this, "Error cargando datos de revisión (preguntas=${preguntas.size}, respuestas=${respuestasUsuario.size}). Vuelve al quiz e inténtalo de nuevo.", Toast.LENGTH_LONG).show()
            Log.e(TAG, "Datos inválidos para la revisión: preguntas=${preguntas.size}, respuestas=${respuestasUsuario.size}")
            // No llamar a finish() para ver la pantalla y los toasts
            return
        }

        // Construir cada item con manejo por-item: intentar inflar, y si falla crear programáticamente
        for ((index, pregunta) in preguntas.withIndex()) {
            val respuestaIndex = respuestasUsuario[index]
            var itemView: View? = null
            var usedProgrammatic = false

            try {
                itemView = layoutInflater.inflate(R.layout.item_review, contenedor, false)
            } catch (e: Exception) {
                Log.e(TAG, "Inflate de item_review falló para index=$index, se creará programáticamente", e)
                usedProgrammatic = true
                itemView = createProgrammaticItem(pregunta, respuestaIndex)
            }

            if (!usedProgrammatic) {
                try {
                    val tvPregunta = itemView.findViewById<TextView>(R.id.tvReviewPregunta)
                    val tvTuRespuesta = itemView.findViewById<TextView>(R.id.tvReviewTuRespuesta)
                    val tvCorrecta = itemView.findViewById<TextView>(R.id.tvReviewCorrecta)
                    val tvIcono = itemView.findViewById<TextView>(R.id.tvReviewIcono)

                    val correcto = pregunta.respuestaCorrecta == respuestaIndex

                    tvPregunta.text = pregunta.pregunta
                    tvCorrecta.text = "✔ Correcta: ${pregunta.opciones[pregunta.respuestaCorrecta]}"

                    if (correcto) {
                        tvIcono.text = "✅"
                        tvTuRespuesta.text = "Tu respuesta: ${pregunta.opciones[respuestaIndex]}"
                        tvTuRespuesta.setTextColor(getColor(R.color.quiz_correcto))
                    } else {
                        tvIcono.text = "❌"
                        tvTuRespuesta.text = "Tu respuesta: ${pregunta.opciones[respuestaIndex]}"
                        tvTuRespuesta.setTextColor(getColor(R.color.quiz_incorrecto))
                    }

                    contenedor.addView(itemView)
                } catch (e: Exception) {
                    Log.e(TAG, "Error al poblar item inflado, se usará versión programática para index=$index", e)
                    val fallback = createProgrammaticItem(pregunta, respuestaIndex)
                    contenedor.addView(fallback)
                }
            } else {
                // Ya está creado programáticamente, agregar
                contenedor.addView(itemView)
            }
        }

        // 🔥 VERSIÓN RECOMENDADA — Al presionar atrás vuelve al ResultadoActivity
        onBackPressedDispatcher.addCallback(this) {
            finish()
        }
    }

    private fun createProgrammaticItem(pregunta: QuizQuestion, respuestaIndex: Int): View {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 28, 28, 28)
            setBackgroundColor(Color.parseColor("#1AFFFFFF")) // fondo similar a quiz_card
            val lp = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            lp.setMargins(0, 0, 0, 24)
            layoutParams = lp
        }

        val tvIcono = TextView(this).apply {
            text = "❌"
            textSize = 32f
        }

        val tvPregunta = TextView(this).apply {
            text = pregunta.pregunta
            setTextColor(Color.WHITE)
            textSize = 18f
        }

        val tvTuRespuesta = TextView(this).apply {
            text = "Tu respuesta: ${safeOption(pregunta, respuestaIndex)}"
            setTextColor(getColor(R.color.quiz_incorrecto))
        }

        val tvCorrecta = TextView(this).apply {
            text = "✔ Correcta: ${safeOption(pregunta, pregunta.respuestaCorrecta)}"
            setTextColor(getColor(android.R.color.holo_green_light))
        }

        // Ajustar si es correcto o no
        if (pregunta.respuestaCorrecta == respuestaIndex) {
            tvIcono.text = "✅"
            tvTuRespuesta.setTextColor(getColor(R.color.quiz_correcto))
        }

        container.addView(tvIcono)
        container.addView(tvPregunta)
        container.addView(tvTuRespuesta)
        container.addView(tvCorrecta)

        return container
    }

    private fun safeOption(pregunta: QuizQuestion, idx: Int): String {
        return if (idx in pregunta.opciones.indices) pregunta.opciones[idx] else "(sin dato)"
    }
}
