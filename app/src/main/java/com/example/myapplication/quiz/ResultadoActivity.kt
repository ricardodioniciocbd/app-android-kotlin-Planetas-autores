package com.example.myapplication.quiz

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R
import org.json.JSONArray
import org.json.JSONObject

class ResultadoActivity : AppCompatActivity() {

    private val TAG = "ResultadoActivity"
    private lateinit var respuestasUsuario: ArrayList<Int>
    private lateinit var preguntas: ArrayList<QuizQuestion>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        val puntaje = intent.getIntExtra("puntaje", 0)
        val total = intent.getIntExtra("total", 0)

        respuestasUsuario = intent.getIntegerArrayListExtra("respuestasUsuario") ?: arrayListOf()
        preguntas = intent.getParcelableArrayListExtra("preguntas") ?: arrayListOf()

        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        val tvEmoji = findViewById<TextView>(R.id.tvEmoji)
        val tvMensaje = findViewById<TextView>(R.id.tvMensaje)
        val btnMenuQuiz = findViewById<Button>(R.id.btnMenuQuiz)
        val btnVerRespuestas = findViewById<Button>(R.id.btnVerRespuestas)

        val porcentaje = (puntaje.toFloat() / total) * 100

        when {
            porcentaje == 100f -> {
                tvEmoji.text = "🏆✨"
                tvMensaje.text = "¡Perfecto! Eres un crack 🚀"
            }
            porcentaje >= 80f -> {
                tvEmoji.text = "🌟😎"
                tvMensaje.text = "¡Excelente trabajo! Sigue así ⭐"
            }
            porcentaje >= 50f -> {
                tvEmoji.text = "👍🙂"
                tvMensaje.text = "¡Bien hecho! Puedes mejorar 💪"
            }
            else -> {
                tvEmoji.text = "😅📘"
                tvMensaje.text = "No te rindas, inténtalo de nuevo 💫"
            }
        }

        tvResultado.text = "Tu puntaje: $puntaje / $total"

        btnMenuQuiz.setOnClickListener {
            val intent = Intent(this, QuizMenuActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }

        btnVerRespuestas.setOnClickListener {
            // Antes de iniciar, comprobar que los datos están presentes
            if (preguntas.isEmpty() || respuestasUsuario.isEmpty() || preguntas.size != respuestasUsuario.size) {
                Toast.makeText(this, "No hay datos para mostrar. Intenta completar el quiz nuevamente.", Toast.LENGTH_LONG).show()
                Log.e(TAG, "Intent a Review bloqueado: preguntas=${preguntas.size}, respuestas=${respuestasUsuario.size}")
                return@setOnClickListener
            }

            val intentToReview = Intent(this, ReviewActivity::class.java)

            // Reenviar las extras que recibimos (más robusto que reconstruir manualmente)
            this.intent.extras?.let { bundle ->
                intentToReview.putExtras(bundle)
            }

            // Además enviar JSON con las preguntas (fallback si Parcelable falla en algún dispositivo)
            try {
                val preguntasJson = JSONArray()
                preguntas.forEach { pq ->
                    val obj = JSONObject()
                    obj.put("pregunta", pq.pregunta)
                    val opcionesArr = JSONArray()
                    pq.opciones.forEach { opcionesArr.put(it) }
                    obj.put("opciones", opcionesArr)
                    obj.put("respuestaCorrecta", pq.respuestaCorrecta)
                    preguntasJson.put(obj)
                }
                intentToReview.putExtra("preguntas_json", preguntasJson.toString())
            } catch (e: Exception) {
                Log.w(TAG, "No se pudo serializar preguntas a JSON", e)
            }

            // Enviar respuestas como IntegerArrayList por si acaso
            intentToReview.putIntegerArrayListExtra("respuestasUsuario", respuestasUsuario)

            startActivity(intentToReview)
        }
    }
}
