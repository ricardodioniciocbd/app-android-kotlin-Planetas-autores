package com.example.myapplication.quiz

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityQuizMenuBinding

class QuizMenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQuizMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityQuizMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnQuizPlanetas.setOnClickListener {
            abrirQuiz("planetas")
        }

        binding.btnQuizAutores.setOnClickListener {
            abrirQuiz("autores")
        }

        binding.btnQuizMixto.setOnClickListener {
            abrirQuiz("mixto")
        }
    }

    private fun abrirQuiz(tipo: String) {
        val intent = Intent(this, QuizActivity::class.java)
        intent.putExtra("tipoQuiz", tipo)
        startActivity(intent)
    }
}
