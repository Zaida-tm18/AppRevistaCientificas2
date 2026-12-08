package com.example.apprevistacientificas2

import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.apprevistacientificas2.adapters.IssueAdapter
import com.example.apprevistacientificas2.api.Api
import com.example.apprevistacientificas2.models.Issue

class IssuesActivity : AppCompatActivity() {
    private val datos = mutableListOf<Issue>()
    private val adaptador = IssueAdapter(datos)
    private lateinit var id: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_issues)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        id = intent.getStringExtra("journal_id").orEmpty()
        if (id.isBlank()) { finish(); return }
        configurarLista("Ediciones de la revista", adaptador) { cargar() }
        mostrarDetalle(
            "Regresar a Revistas", intent.getStringExtra("titulo").orEmpty(),
            "${intent.getStringExtra("sigla").orEmpty().uppercase()} · EDICIONES PUBLICADAS",
            intent.getStringExtra("portada").orEmpty()
        )
        cargar()
    }

    private fun cargar() {
        val estado = findViewById<TextView>(R.id.estado)
        estado.text = "Cargando ediciones…"
        Api.cancelar(this, this)
        Api.get(this, this, "issues.php?j_id=${Uri.encode(id)}", { arr ->
            datos.clear()
            for (i in 0 until arr.length())
                arr.optJSONObject(i)?.let { datos.add(Issue.desde(it)) }
            adaptador.notifyDataSetChanged()
            estado.text = if (datos.isEmpty()) "Sin ediciones · Reintentar"
            else "${datos.size} ediciones encontradas · Tocar para actualizar"
        }, { estado.text = "$it · Tocar para reintentar" })
    }

    override fun onDestroy() {
        Api.cancelar(this, this)
        super.onDestroy()
    }
}