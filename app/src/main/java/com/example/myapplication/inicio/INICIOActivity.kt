package com.example.myapplication.inicio

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.MotionEvent
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R
import com.example.myapplication.planetas.PlanetaActivity

class INICIOActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inicio)

        val imgUniverso = findViewById<ImageView>(R.id.img_universo)

        imgUniverso.setOnTouchListener { _, event: MotionEvent ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                val x = event.x
                val y = event.y

                Log.d("TOQUE_UNIVERSO", "x: $x, y: $y")

                val planeta = detectarPlaneta(x, y)
                if (planeta != null) {
                    val intent = Intent(this, PlanetaActivity::class.java)
                    intent.putExtra("nombre", planeta)
                    intent.putExtra("descripcion", "Esta es la descripción del planeta $planeta")
                    startActivity(intent)
                }
            }
            true
        }
    }

    private fun detectarPlaneta(x: Float, y: Float): String? {
        return when {
            x in 100f..300f && y in 1050f..1250f -> "Sol"
            x in 500f..600f && y in 1300f..1450f -> "Tierra"
            x in 600f..700f && y in 1150f..1300f -> "Marte"
            else -> null
        }
    }
}
