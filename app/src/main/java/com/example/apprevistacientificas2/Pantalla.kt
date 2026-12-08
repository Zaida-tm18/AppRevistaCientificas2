package com.example.apprevistacientificas2

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
fun AppCompatActivity.configurarLista(
    titulo: String, adaptador: RecyclerView.Adapter<*>, recargar: () -> Unit
) {
    setContentView(R.layout.activity_lista)
    findViewById<TextView>(R.id.encabezado).text = titulo
    findViewById<TextView>(R.id.estado).setOnClickListener { recargar() }
    findViewById<RecyclerView>(R.id.lista).apply {
        layoutManager = LinearLayoutManager(this@configurarLista)
        adapter = adaptador
    }
    ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.raiz)) { v, w ->
        val i = w.getInsets(WindowInsetsCompat.Type.systemBars())
        v.setPadding(i.left, i.top, i.right, i.bottom)
        w
    }
}

fun AppCompatActivity.mostrarDetalle(
    regresar: String, titulo: String, subtitulo: String, portada: String
) {
    findViewById<View>(R.id.cabeceraInicio).visibility = View.GONE
    findViewById<View>(R.id.cabeceraDetalle).visibility = View.VISIBLE
    findViewById<View>(R.id.regresar).apply {
        visibility = View.VISIBLE
        setOnClickListener { finish() }
    }
    findViewById<TextView>(R.id.textoRegresar).text = regresar
    findViewById<TextView>(R.id.tituloCabecera).text = titulo
    findViewById<TextView>(R.id.subtituloCabecera).text = subtitulo
    Glide.with(this).load(portada)
        .placeholder(android.R.drawable.ic_menu_gallery)
        .error(android.R.drawable.ic_menu_gallery)
        .into(findViewById<ImageView>(R.id.portadaCabecera))
}
