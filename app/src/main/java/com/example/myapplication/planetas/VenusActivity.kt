package com.example.myapplication.planetas

import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R

class VenusActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_venus)

        val titulo = findViewById<TextView>(R.id.tv_nombre)
        val descripcion = findViewById<TextView>(R.id.tv_descripcion)
        val video = findViewById<VideoView>(R.id.vv_planeta)

        titulo.text = "Venus"
        descripcion.text = "Venus es el segundo planeta del sistema solar, extremadamente caliente."

        val uri = Uri.parse("android.resource://$packageName/${R.raw.venus}")
        video.setVideoURI(uri)
        video.setOnPreparedListener { it.isLooping = true }
        video.start()
    }
}
