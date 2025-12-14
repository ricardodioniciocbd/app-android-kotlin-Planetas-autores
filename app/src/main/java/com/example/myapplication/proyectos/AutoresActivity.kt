package com.example.myapplication

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import android.view.animation.AnimationUtils

class AutoresActivity : AppCompatActivity() {

    // Datos de cada autor
    data class Autor(
        val nombre: String,
        val imagenRes: Int,
        val videoRes: Int,
        val audioRes: Int?,
        val descripcion: String
    )

    private lateinit var gridAutores: GridLayout

    // Lista de autores
    private val autores = listOf(
        Autor(
            "Johannes Kepler",
            R.drawable.kepler,
            R.raw.kepler_video,
            R.raw.kepler_audio,
            "Yo, Johannes Kepler, y el secreto de Marte, año de 1605, Marte se convirtió en mi mayor desafío. Con las detalladas observaciones de ticho braje, intenté encajarlo en órbitas circulares, pero su posición siempre fallaba. Su extraño movimiento retrogrado, avanzando y retrocediendo en el cielo, me mostró que los antiguos modelos estaban equivocados.\n" +
                    "Tras meses de cálculos incansables, comprendí la verdad. Marte describe una órbita elíptica, acercándose y alejándose del sol y cambiando su velocidad."
        ),
        Autor(
            "Nicolás Copérnico",
            R.drawable.copernico,
            R.raw.copernico_video,
            R.raw.copernico_audio,
            "Yo, Nicolás Copérnico, descubrí desde 1507 cuando mis primeros cálculos comenzaron a revelar un orden distinto al aceptado, comprendí que algo no encajaba en el viejo sistema de Tolomeo. Observando el cielo noche tras noche, comparando oposiciones y refinando tablas, descubrí que los planetas no podían girar en torno a la Tierra sin forzar artificios. Fue entonces cuando una idea, audaz para algunos, evidente para mi, tomó forma.\n" +
                    "El sol debía ocupar el centro. En el año 1543 presenté el modelo heliocéntrico, mostrando que la Tierra es quien se mueve, gira y viaja alrededor del sol, y no al contrario."
        ),
        Autor(
            "Isaac Newton",
            R.drawable.newton,
            R.raw.newton_video,
            R.raw.newton_audio,
            "En el año 1666, mientras me encontraba en Gullsorpe por la peste que cerró Cambridge,\n" +
                    "observé caer una manzana del árbol del jardín.\n" +
                    "Es ese simple hecho despertó en mí una pregunta.\n" +
                    "¿Qué fuerza la hace caer? ¿Será la misma que guía la luna?\n" +
                    "A partir de aquel momento, dediqué días y noches a cálculos, comparaciones y meditaciones.\n" +
                    "Comprendí que la atracción no era un fenómeno local, sino universal.\n" +
                    "Todos los cuerpos se atraen entre sí con una fuerza proporcional a sus masas\n" +
                    "e inversamente proporcional al cuadrado de la distancia que lo separa.\n" +
                    "Así nació la idea de lo que más tarde llamaría ley de la gravitación universal.\n" +
                    "Años después, en 1687, publicé esta idea en mis principios matemáticas,\n" +
                    "presentando al mundo la ley de la gravitación universal."
        ),
        Autor(
            "Johann Gotfried",
            R.drawable.gotfried,
            R.raw.gotfried_video,
            R.raw.gotfried_audio,
            "Yo, yo, Hangale. En la noche del 23 de septiembre de 1846, en el Observatorio de Berlín, seguí las coordenadas que Urbán Le Berrier había calculado solo con matemáticas. Apunté mi telescopio hacia la Constelación de Acuario y allí apareció un pequeño disco azulado, distinto de las estrellas.\n" +
                    "De inmediato supe que estábamos ante un nuevo planeta. Habíamos encontrado Neptuno exactamente donde los cálculos lo predijeron. Fue un momento único, la matemática revelando un mundo jamás visto."
        ),
        Autor(
            "Galileo Galilei",
            R.drawable.galileo,
            R.raw.galileo_video,
            R.raw.galileo_audio,
            "Saturno. En 1610, observé Saturno y lo vi con extrañas alas a sus costados. No sabía\n" +
                    "entonces que eran anillos, pero comprendí que aquel planeta escondió un misterio enorme.\n" +
                    "Saturno me recordó que el cielo guarda maravillas, aun fue una noche fría de enero de 1610,\n" +
                    "cuando al dirigir mi telescopio hacia su luz firme, vi tres pequeñas estrellas junto a él.\n" +
                    "Al día siguiente habían cambiado del lugar y al siguiente también. Noche tras noche la\n" +
                    "absorbe hasta comprobar que no eran estrellas sino pequeños mundos que giraban alrededor del planeta.\n" +
                    "Más tarde vi un cuarto. Aquellos cuatro puntos, hoy llamados Ior, Europa,\n" +
                    "ganíme de estar. A puntar mi telescopio hacia él siempre fue un desafío. Jamás se aleja\n" +
                    "demasiado del resplandor solar. Sin embargo, en mis noches de estudio pude verlo moverse de manera\n" +
                    "extraña, siempre cerca del sol. No pude distinguir fases tan claras como las de venus, pero sí\n" +
                    "observé que su brillo y su posición cambiaban de forma que no encajaba en nuestro viejo sistema\n" +
                    "terrenal. Comprendí que también él seguía un camino alrededor del sol. Cuando observé a que el\n" +
                    "brillante lucero a través de mi telescopio descubría algo que me estremeció. Mostraba fases igual que\n" +
                    "nuestra luna. Lo vi crecer, disminuir, cambiar su figura y luminosidad. Ningún modelo que\n" +
                    "colocara a la tierra en el centro podía explicar aquello. Solo el modelo elio centricolo hacía.\n" +
                    "Venus se convirtió en la prueba visible de que la tierra no era el centro del cosmos."
        ) ,
        Autor(
            nombre = "Misiones Espaciales",
            imagenRes = R.drawable.misiones,  // Imagen que agregaste
            videoRes = R.raw.misiones,
            audioRes = null,
            descripcion = "Resumen de las principales misiones espaciales de la historia..."
    )

    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_autores)

        gridAutores = findViewById(R.id.grid_autores)

        // Por cada autor, crear imagen + botón
        for (autor in autores) {
            val itemLayout = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                layoutParams = GridLayout.LayoutParams().apply {
                    width = 0
                    height = GridLayout.LayoutParams.WRAP_CONTENT
                    columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                    setMargins(16, 16, 16, 16)
                }
                gravity = android.view.Gravity.CENTER
            }

            val imageView = ImageView(this).apply {
                setImageResource(autor.imagenRes)
                layoutParams = LinearLayout.LayoutParams(400, 400).apply {
                    bottomMargin = 16
                }
                scaleType = ImageView.ScaleType.FIT_CENTER
            }

            val button = Button(this).apply {
                text = autor.nombre
                setBackgroundResource(R.drawable.rounded_button)
                setTextColor(Color.WHITE)
                setPadding(24, 12, 24, 12)
                textSize = 14f
                setOnClickListener {
                    val anim = AnimationUtils.loadAnimation(context, R.anim.boton_presionado)
                    this.startAnimation(anim)

                    val intent = Intent(this@AutoresActivity, AutorDetalleActivity::class.java).apply {
                        putExtra("nombre", autor.nombre)
                        putExtra("videoResId", autor.videoRes)
                        putExtra("audioResId", autor.audioRes ?: -1)
                        putExtra("descripcion", autor.descripcion)
                    }
                    startActivity(intent)
                    overridePendingTransition(R.anim.fade_in, R.anim.fade_out) // opcional
                }
            }

            itemLayout.addView(imageView)
            itemLayout.addView(button)
            gridAutores.addView(itemLayout)
        }
    }
}
