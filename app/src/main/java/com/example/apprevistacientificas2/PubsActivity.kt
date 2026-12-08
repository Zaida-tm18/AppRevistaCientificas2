package com.example.apprevistacientificas2

import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.apprevistacientificas2.adapters.PublicacionAdapter
import com.example.apprevistacientificas2.api.Api
import com.example.apprevistacientificas2.models.Publicacion

class PubsActivity : AppCompatActivity() {
    private val datos = mutableListOf<Publicacion>()
    private val adaptador = PublicacionAdapter(datos)
    private lateinit var id: String
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        id = intent.getStringExtra("issue_id").orEmpty()
        if (id.isBlank()) { finish(); return }
        configurarLista("Artículos científicos", adaptador) { cargar() }
        mostrarDetalle(
            "Regresar a Ediciones", intent.getStringExtra("titulo").orEmpty(),
            intent.getStringExtra("meta").orEmpty(),
            intent.getStringExtra("portada").orEmpty()
        )
        cargar()
    }
    private fun cargar() {
        val estado = findViewById<TextView>(R.id.estado)
        estado.text = "Cargando artículos…"
        Api.cancelar(this, this)
        Api.get(this, this, "pubs.php?i_id=${Uri.encode(id)}", { arr ->
            datos.clear()
            for (i in 0 until arr.length())
                arr.optJSONObject(i)?.let { datos.add(Publicacion.desde(it)) }
            adaptador.notifyDataSetChanged()
            estado.text = if (datos.isEmpty()) "Sin artículos · Reintentar"
            else "${datos.size} artículos científicos · Tocar para actualizar"
        }, { estado.text = "$it · Tocar para reintentar" })
    }
    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}
