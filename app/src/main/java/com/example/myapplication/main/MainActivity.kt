package com.example.myapplication.main

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.inicio.INICIOActivity
import com.example.myapplication.AutoresActivity
import com.example.myapplication.R
import com.google.android.material.button.MaterialButton
import com.example.myapplication.quiz.QuizMenuActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity)

        Log.d("ANDROID_VERSION", "API = ${android.os.Build.VERSION.SDK_INT}")

        // BOTÓN INICIO
        findViewById<MaterialButton>(R.id.btn_inicio).setOnClickListener {
            startActivity(Intent(this, INICIOActivity::class.java))
        }

        // BOTÓN PROYECTOS (Autoress)
        findViewById<MaterialButton>(R.id.btn_proyectos).setOnClickListener {
            startActivity(Intent(this, AutoresActivity::class.java))
        }

        // BOTÓN QUIZ
        findViewById<MaterialButton>(R.id.btn_quiz).setOnClickListener {
            startActivity(Intent(this, QuizMenuActivity::class.java))
        }
    }
}
