package com.example.myapplication.planetas

import android.net.Uri
import android.os.Bundle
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

        titulo.text = nombre

        // Mapea nombre → raw ID del video
        val rawId = when (nombre.lowercase()) {
            "mercurio" -> R.raw.mercurio_info
            "venus" -> R.raw.venus_info
            "tierra" -> R.raw.tierra_info
            "marte" -> R.raw.marte_info
            "jupiter" -> R.raw.jupiter_info//
            "saturno" -> R.raw.saturno_info //
            "urano" -> R.raw.urano_info
            "neptuno" -> R.raw.neptuno_info
            "sol" -> R.raw.sol_info
            else -> null
        }

        // 🎥 Iniciar video sin audio
        if (rawId != null) {
            val uri = Uri.parse("android.resource://$packageName/$rawId")
            videoView.setVideoURI(uri)
            videoView.setOnPreparedListener {
                it.isLooping = true
                it.setVolume(0f, 0f) // 🔇 Mudo siempre
                videoView.start()
            }
        }

        // 📘 Descripción
        descripcion.text = when (nombre.lowercase()) {
            "mercurio" -> """
                Mercurio es el planeta más cercano al Sol y el más pequeño del Sistema Solar.
                Es un planeta rocoso con una superficie llena de cráteres y una atmósfera muy delgada. 
                Su temperatura varía entre -173°C y 427°C.

                Apariencia: Rocosa y gris con cráteres.
                Características: Muy denso y con núcleo de hierro grande.
                Interés: Fascinante por su proximidad al Sol y geología única.
            """.trimIndent()

            "venus" -> """
                Venus es el planeta más caliente del Sistema Solar, con una temperatura de 462°C.
                Su atmósfera densa provoca un efecto invernadero extremo.

                Apariencia: Superficie rocosa oculta por nubes densas.
                Características: Geología activa con volcanes.
                Interés: Clave para entender la evolución de la Tierra.
            """.trimIndent()

            "tierra" -> """
                La Tierra es el único planeta conocido que alberga vida.
                Su atmósfera contiene oxígeno y el 71% está cubierto por agua.

                Apariencia: Azul y verde con nubes blancas.
                Características: Placas tectónicas y campo magnético.
                Interés: Nuestro hogar, vital para la vida.
            """.trimIndent()

            "marte" -> """
                Marte es un planeta rocoso con atmósfera delgada y temperatura promedio de -67°C.

                Apariencia: Superficie roja con cráteres y montañas.
                Características: Volcanes gigantes como Olympus Mons.
                Interés: Principal candidato para exploración humana.
            """.trimIndent()

            "jupiter" -> """
               
                Apariencia: Júpiter tiene una atmósfera gaseosa y una Gran Mancha Roja, un tormenta gigante.
                Características: Júpiter tiene una geología muy activa, con tormentas y vientos muy fuertes.
                Interés: Júpiter es un planeta importante para estudiar la formación del Sistema Solar y la posibilidad de vida en otros planetas
            """.trimIndent()

            "saturno" -> """
                Saturno es famoso por su sistema de anillos.
                Es un gigante gaseoso con baja densidad.

                Apariencia: Anillos brillantes y bandas suaves.
                Características: Vientos y tormentas intensas.
                Interés: Importante para el estudio de formación planetaria.
            """.trimIndent()

            "urano" -> """
                Urano es un gigante helado con inclinación extrema.

                Apariencia: Azul verdoso.
                Características: Gira acostado, tiene anillos tenues.
                Interés: Misterioso por su inclinación y estructura.
            """.trimIndent()

            "neptuno" -> """
                Neptuno es el planeta más lejano.
                Gigante de hielo con vientos de más de 2000 km/h.

                Apariencia: Azul intenso.
                Características: Tormentas y vientos extremos.
                Interés: Clave para estudiar límites del sistema solar.
            """.trimIndent()

            "sol" -> """
                El Sol es una estrella que produce toda la energía que hace posible la vida.

                Capas: Núcleo, zona radiativa, zona convectiva, fotosfera, cromosfera y corona.
                Interés: Fuente total de luz, calor y vida.
            """.trimIndent()

            else -> "Descripción no disponible."
        }
    }
}
