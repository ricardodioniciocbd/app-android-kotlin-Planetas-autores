package com.example.myapplication.planetas

import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R

class NeptunoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_neptuno)

        val titulo = findViewById<TextView>(R.id.tv_nombre)
        val descripcion = findViewById<TextView>(R.id.tv_descripcion)
        val video = findViewById<VideoView>(R.id.vv_planeta)

        titulo.text = "Neptuno"
        descripcion.text = "Neptuno es el planeta más lejano del sistema solar."

        val uri = Uri.parse("android.resource://$packageName/${R.raw.neptuno}")
        video.setVideoURI(uri)
        video.setOnPreparedListener { it.isLooping = true }
        video.start()
    }
}
