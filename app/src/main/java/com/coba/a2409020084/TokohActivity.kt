package com.coba.a2409020084

import android.app.Activity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TokohActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_tokoh)

        val recyclerTokoh =
            findViewById<RecyclerView>(R.id.recyclerTokoh)

        val daftarTokoh = listOf(

            Tokoh(
                "Gatot Soebroto",
                "Jenderal TNI (Purn.) Gatot Soebroto (lahir di Sumpiuh, Banyumas, Jawa Tengah, 10 Oktober 1907 - meninggal di Jakarta, 11 Juni 1962 pada umur 54 tahun) adalah tokoh perjuangan.",
                R.drawable.gatot_soebroto
            ),

            Tokoh(
                "Ki Hadjar Dewantara",
                "Raden Mas Soewardi Soerjaningrat (EBI: Suwardi Suryaningrat), sejak 1922 menjadi Ki Hadjar Dewantara. Ia merupakan tokoh pendidikan Indonesia.",
                R.drawable.ki_hajar_dewantara
            ),

            Tokoh(
                "Mohammad Hatta",
                "Dr.(HC) Drs. H. Mohammad Hatta (lahir dengan nama Mohammad Athar, dikenal sebagai Bung Hatta; lahir di Fort de Kock, sekarang Bukittinggi, Sumatera Barat).",
                R.drawable.mohammad_hatta
            ),

            Tokoh(
                "Soedirman",
                "Jenderal Besar Raden Soedirman (EYD: Sudirman; lahir 24 Januari 1916 - meninggal 29 Januari 1950 pada umur 34 tahun) adalah seorang perwira tinggi Indonesia.",
                R.drawable.soedirman
            ),

            Tokoh(
                "Soekarno",
                "Dr. (H.C.) Ir. H. Soekarno (ER, EYD: Sukarno), nama lahir: Koesno Sosrodihardjo, lahir di Surabaya, Jawa Timur, 6 Juni 1901.",
                R.drawable.soekarno
            ),

            Tokoh(
                "Pattimura",
                "Thomas Matulessy yang dikenal sebagai Kapitan Pattimura lahir pada 8 Juni 1783. Ia memimpin perlawanan rakyat Maluku terhadap Belanda pada tahun 1817.",
                R.drawable.pattimura
        ),

        Tokoh(
            "R.A. Kartini",
            "Raden Ajeng Kartini lahir di Jepara pada 21 April 1879. Ia dikenal sebagai pelopor perjuangan pendidikan dan emansipasi perempuan Indonesia.",
            R.drawable.kartini
        )
        )

        recyclerTokoh.layoutManager =
            LinearLayoutManager(this)

        recyclerTokoh.adapter =
            TokohAdapter(daftarTokoh)
    }
}