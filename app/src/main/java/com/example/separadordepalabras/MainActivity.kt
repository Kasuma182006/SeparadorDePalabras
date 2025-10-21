package com.example.separadordepalabras

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.separadordepalabras.databinding.ActivityMainBinding

lateinit var binding: ActivityMainBinding
val diccionarioProductos = mapOf(
    "carne" to modelo ("carne","nevera"),
    "cordero" to modelo ("carne", "nevera"),
    "cerdo" to modelo ("carne","nevera"),
    "pollo" to modelo ("pollo","nevera"),
    "gallo" to modelo ("pollo", "nevera"),
    "gallina" to modelo ("pollo", "nevera"),
    "arroz" to modelo ("arroz", "abarrotes"),
    "grano" to modelo ("arroz", "abarrotes"),
    "aceite vegetal" to modelo ("aceite", "abarrotes"),
    "aceite" to modelo ("aceite", "abarrotes"),
    "papa" to modelo ("papa", "fruver"),
    "patata" to modelo ("papa", "fruver"),
    "tuberculo" to modelo ("papa", "fruver")
)
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets


        }

        evento()
    }
}

 fun evento() {
     binding.boton.setOnClickListener {
         val palabra = binding.texto.text.toString()

        var palabraProcesada = procesarCompra(palabra)

         binding.resultado.text = palabraProcesada.first.toString() + "valor monto: " + palabraProcesada.second

     }
 }

fun procesarCompra(palabra:String): Pair<Map<String,Int>,Int> {
    val categoriasRotadas = mutableMapOf<String,Int>()
    var montoTotal = 0
    val palabraSeparada = palabra.lowercase().split(Regex("""[\s,.:]"""))
    for (palabra in palabraSeparada) {
        val producto = diccionarioProductos[palabra]

        if (producto != null ) {
            categoriasRotadas[producto.categoria] = categoriasRotadas.getOrDefault(producto.categoria,0) + 1


        }

        var montoDetectado = procesarMonto(palabra)
        if (montoDetectado != null) {
            montoTotal += montoDetectado
        }

    }

    return Pair (categoriasRotadas,montoTotal)
}

fun procesarMonto(palabra: String):Int? {
    return when {
        palabra.matches(Regex("""\d+k""")) -> {
            // "20k" → 20000
            val base = palabra.removeSuffix("k").toIntOrNull()
            base?.times(1000)
        }
        palabra.matches(Regex("""\d{1,3}(\.\d{3})+""")) -> {
            // "20.000" → 20000
            palabra.replace(".", "").toIntOrNull()
        }
        palabra.matches(Regex("""\d+""")) -> {
            // "20000" → 20000
            palabra.toIntOrNull()
        }
        else -> null
    }
}
