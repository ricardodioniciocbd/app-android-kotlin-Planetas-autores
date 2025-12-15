package com.example.myapplication.inicio

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.example.myapplication.R
import com.example.myapplication.planetas.PlanetaActivity

class INICIOActivity : AppCompatActivity() {

    private lateinit var previewFrame: FrameLayout
    private lateinit var previewPlayerView: PlayerView
    private lateinit var previewPlanetName: TextView
    private lateinit var exoPlayer: ExoPlayer

    private val handler = Handler(Looper.getMainLooper())
    private var isPreviewVisible = false
    private var previewRunnable: Runnable? = null
    private var touchStartTime = 0L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inicio)

        previewFrame = findViewById(R.id.frame_preview)
        previewPlayerView = findViewById(R.id.exo_preview_player)
        previewPlanetName = findViewById(R.id.planet_preview_name)

        exoPlayer = ExoPlayer.Builder(this).build()
        previewPlayerView.player = exoPlayer
        exoPlayer.volume = 0f
        exoPlayer.repeatMode = ExoPlayer.REPEAT_MODE_ONE

        configurarPlaneta("Sol", R.id.video_sol, R.raw.sol)
        configurarPlaneta("Tierra", R.id.video_tierra, R.raw.tierra)
        configurarPlaneta("Marte", R.id.video_marte, R.raw.marte)
        configurarPlaneta("Venus", R.id.video_venus, R.raw.venus)
        configurarPlaneta("Urano", R.id.video_urano, R.raw.urano)
        configurarPlaneta("Neptuno", R.id.video_neptuno, R.raw.neptuno)
        configurarPlaneta("Mercurio", R.id.video_mercurio, R.raw.mercurio)
        configurarPlaneta("Jupiter", R.id.video_jupiter, R.raw.jupiter)

    }

    private fun configurarPlaneta(nombre: String, viewId: Int, rawRes: Int) {
        val videoView = findViewById<VideoView>(viewId)
        val uri = Uri.parse("android.resource://$packageName/$rawRes")

        videoView.setVideoURI(uri)
        videoView.setOnPreparedListener {
            it.isLooping = true
            it.setVolume(0f, 0f)
            videoView.start()
        }

        videoView.setOnTouchListener { _, event ->
            when (event.action) {

                MotionEvent.ACTION_DOWN -> {
                    touchStartTime = System.currentTimeMillis()

                    previewRunnable = Runnable {
                        mostrarPreview(nombre, rawRes)
                        isPreviewVisible = true
                    }
                    handler.postDelayed(previewRunnable!!, 300)
                }

                MotionEvent.ACTION_UP -> {
                    handler.removeCallbacks(previewRunnable!!)
                    val duration = System.currentTimeMillis() - touchStartTime

                    if (!isPreviewVisible && duration < 300) {
                        abrirPlaneta(nombre)
                    } else if (isPreviewVisible) {
                        ocultarPreview()
                    }
                }

                MotionEvent.ACTION_CANCEL -> {
                    handler.removeCallbacks(previewRunnable!!)
                    if (isPreviewVisible) ocultarPreview()
                }
            }
            true
        }
    }

    private fun abrirPlaneta(nombre: String) {
        val intent = Intent(this, PlanetaActivity::class.java)
        intent.putExtra("nombre", nombre)
        startActivity(intent)
    }

    private fun mostrarPreview(nombre: String, rawRes: Int) {
        val uri = Uri.parse("android.resource://$packageName/$rawRes")
        val mediaItem = MediaItem.fromUri(uri)

        exoPlayer.apply {
            stop()
            clearMediaItems()
            setMediaItem(mediaItem)
            prepare()
            play()
        }

        previewPlanetName.text = nombre
        previewPlanetName.alpha = 0f
        previewPlanetName.visibility = View.VISIBLE
        previewPlanetName.animate().alpha(1f).setDuration(250).start()

        previewFrame.apply {
            alpha = 0f
            scaleX = 0.8f
            scaleY = 0.8f
            visibility = View.VISIBLE
            animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(250).start()
        }
    }

    private fun ocultarPreview() {
        isPreviewVisible = false

        previewFrame.animate()
            .alpha(0f)
            .scaleX(0.8f)
            .scaleY(0.8f)
            .setDuration(200)
            .withEndAction {
                previewFrame.visibility = View.GONE
                previewPlanetName.visibility = View.GONE
                exoPlayer.pause()
                exoPlayer.clearMediaItems()
            }
            .start()

        previewPlanetName.animate().alpha(0f).setDuration(200).start()
    }

    override fun onDestroy() {
        super.onDestroy()
        exoPlayer.release()
    }
}
