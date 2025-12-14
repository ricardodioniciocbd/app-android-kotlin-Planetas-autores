package com.example.myapplication

import android.media.MediaPlayer
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.TextView
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity

class AutorDetalleActivity : AppCompatActivity() {

    private var mediaPlayer: MediaPlayer? = null
    private lateinit var videoView: VideoView
    private lateinit var descripcionText: TextView
    private lateinit var tituloText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_autor_detalle)

        val nombre = intent.getStringExtra("nombre") ?: "Autor"
        val videoResId = intent.getIntExtra("videoResId", -1)
        val audioResId = intent.getIntExtra("audioResId", -1)
        val descripcion = intent.getStringExtra("descripcion") ?: "Sin descripción"

        tituloText = findViewById(R.id.tv_autor_nombre)
        videoView = findViewById(R.id.video_autor)
        descripcionText = findViewById(R.id.tv_autor_descripcion)

        tituloText.text = nombre
        descripcionText.text = descripcion

        // Fondo temporal mientras carga el video
        videoView.setBackgroundColor(0xFF000000.toInt())

        if (videoResId != -1) {
            val uri = Uri.parse("android.resource://$packageName/$videoResId")
            videoView.setVideoURI(uri)

            videoView.setOnPreparedListener { mp ->
                mp.isLooping = true

                // Remover fondo temporal
                videoView.setBackgroundColor(0x00000000)

                // Aplicar animación AQUÍ (cuando el video YA ESTÁ LISTO)
                val anim = AnimationUtils.loadAnimation(this, R.anim.fade_in_zoom)
                videoView.startAnimation(anim)

                videoView.start()
            }
        }

        if (audioResId != -1) {
            mediaPlayer = MediaPlayer.create(this, audioResId)
            mediaPlayer?.isLooping = true
            mediaPlayer?.start()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}
