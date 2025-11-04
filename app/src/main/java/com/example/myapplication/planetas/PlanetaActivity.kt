package com.example.myapplication.planetas

import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R

class PlanetaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_planeta)

        val nombre = intent.getStringExtra("nombre") ?: return

        val titulo = findViewById<TextView>(R.id.tv_nombre)
        val descripcion = findViewById<TextView>(R.id.tv_descripcion)
        val videoView = findViewById<VideoView>(R.id.vv_planeta)
        val imageView = findViewById<ImageView>(R.id.iv_planeta)

        titulo.text = nombre

        // Mostrar VIDEO si existe
        val rawId = when (nombre.lowercase()) {
            "venus" -> R.raw.venus
            "urano" -> R.raw.urano
            "neptuno" -> R.raw.neptuno
            else -> null
        }

        if (rawId != null) {
            val uri = Uri.parse("android.resource://$packageName/$rawId")
            videoView.setVideoURI(uri)
            videoView.setOnPreparedListener { it.isLooping = true }
            videoView.start()
            videoView.visibility = VideoView.VISIBLE
        } else {
            // Si no hay video, muestra imagen de respaldo
            val imgRes = when (nombre.lowercase()) {
                "sol" -> R.drawable.sol // asegúrate de tener esta imagen en drawable
                "tierra" -> R.drawable.ss // ejemplo
                "marte" -> R.drawable.space_background
                else -> R.drawable.ic_launcher_background
            }
            imageView.setImageResource(imgRes)
            imageView.visibility = ImageView.VISIBLE
        }

        // Descripciones
        descripcion.text = when (nombre.lowercase()) {
            "venus" -> "Venus es el segundo planeta del sistema solar, muy caluroso."
            "urano" -> "Urano es un gigante helado con una inclinación muy particular."
            "neptuno" -> "Neptuno es el planeta más lejano, de color azul intenso."
            "sol" -> "El Sol es una estrella que provee luz y calor."
            "tierra" -> "La Tierra es el único planeta con vida conocida."
            "marte" -> "Marte es el planeta rojo, posible destino de exploración humana."
            else -> "Descripción no disponible."
        }
    }
}
