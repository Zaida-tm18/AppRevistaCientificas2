package com.example.apprevistacientificas2.adapters

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.apprevistacientificas2.PubsActivity
import com.example.apprevistacientificas2.R
import com.example.apprevistacientificas2.models.Issue

class IssueAdapter(private val datos: List<Issue>) :
    RecyclerView.Adapter<IssueAdapter.Holder>() {
    class Holder(p: android.view.View) : RecyclerView.ViewHolder(p) {
        val titulo: TextView = p.findViewById(R.id.titulo)
        val meta: TextView = p.findViewById(R.id.meta)
        val fecha: TextView = p.findViewById(R.id.fecha)
        val doi: TextView = p.findViewById(R.id.doi)
        val portada: ImageView = p.findViewById(R.id.portada)
    }
    override fun onCreateViewHolder(p: ViewGroup, t: Int) = Holder(
        LayoutInflater.from(p.context).inflate(R.layout.item_issue, p, false)
    )
    private fun meta(x: Issue) = "Vol. ${x.volumen} · Núm. ${x.numero} (${x.anio})"
    override fun getItemCount() = datos.size
    override fun onBindViewHolder(h: Holder, pos: Int) {
        val x = datos[pos]
        h.titulo.text = x.titulo
        h.meta.text = meta(x)
        h.fecha.text = "Publicado el: ${x.fecha}"
        h.doi.text = "DOI: ${x.doi}"
        h.doi.visibility = if (x.doi.isBlank()) android.view.View.GONE else android.view.View.VISIBLE
        Glide.with(h.portada).load(x.portada)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery).into(h.portada)
        h.itemView.setOnClickListener {
            val i = Intent(it.context, PubsActivity::class.java)
            i.putExtra("issue_id", x.id)
            i.putExtra("titulo", x.titulo)
            i.putExtra("meta", meta(x))
            i.putExtra("portada", x.portada)
            it.context.startActivity(i)
        }
    }
}
