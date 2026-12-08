package com.example.apprevistacientificas2

import android.app.DownloadManager
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Environment
import android.widget.Toast

object Enlaces {
    fun seguro(url: String): Boolean = runCatching {
        val u = Uri.parse(url)
        u.scheme.equals("https", true) &&
            u.host.equals("revistas.uteq.edu.ec", true)
    }.getOrDefault(false)

    // Abre el DOI en el navegador. Solo se admite doi.org y siempre por HTTPS.
    fun abrirDoi(c: Context, doi: String) {
        val texto = doi.trim()
        val u = Uri.parse(if (texto.startsWith("10.")) "https://doi.org/$texto" else texto)
        val web = u.scheme.equals("https", true) || u.scheme.equals("http", true)
        if (!web || !(u.host.equals("doi.org", true) || u.host.equals("dx.doi.org", true))) {
            Toast.makeText(c, "DOI no válido", Toast.LENGTH_SHORT).show()
            return
        }
        try {
            c.startActivity(Intent(Intent.ACTION_VIEW, u.buildUpon().scheme("https").build()))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(c, "No hay un navegador disponible", Toast.LENGTH_SHORT).show()
        }
    }

    fun descargar(c: Context, vista: String) {
        if (!seguro(vista)) {
            Toast.makeText(c, "Enlace PDF no válido", Toast.LENGTH_SHORT).show()
            return
        }
        val url = vista.replace("/article/view/", "/article/download/")
        try {
            val solicitud = DownloadManager.Request(Uri.parse(url))
                .setTitle("Artículo UTEQ")
                .setNotificationVisibility(
                    DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                .setDestinationInExternalFilesDir(c, Environment.DIRECTORY_DOWNLOADS,
                    "articulo_${System.currentTimeMillis()}.pdf")
            val dm = c.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
            dm.enqueue(solicitud)
            Toast.makeText(c, "Descarga iniciada", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            Toast.makeText(c, "No se pudo descargar", Toast.LENGTH_LONG).show()
        }
    }
}
