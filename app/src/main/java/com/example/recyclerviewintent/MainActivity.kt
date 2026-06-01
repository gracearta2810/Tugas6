package com.example.recyclerviewintent

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var wisataRecyclerView: RecyclerView
    private lateinit var wisataList: ArrayList<Image>
    private lateinit var wisataAdapter: ImageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        wisataList = ArrayList()
        wisataList.add(
            Image(R.drawable.danau_sentani, "Danau Sentani", "Di danau ini juga diadakan Festival Danau Sentani untuk menarik wisatawan. Festival Danau Sentani biasanya diadakan pada pertengahan bulan Juni tiap tahun, FDS sendiri telah ditetapkan sebagai festival tahunan dan masuk dalam kalender pariwisata utama. Festival ini diisi dengan tarian-tarian adat di atas perahu, tarian perang khas Papua, upacara adat seperti penobatan Ondoafi, dan sajian berbagai kuliner khas Papua.")
        )
        wisataList.add(
            Image(R.drawable.raja_ampat, "Raja Ampat", "Kepulauan Raja Ampat adalah gugusan kepulauan yang berlokasi di barat bagian Semenanjung Kepala Burung (Vogelkoop) Pulau Papua. Secara administrasi, gugusan ini berada di bawah Kabupaten Raja Ampat dan Kota Sorong, Provinsi Papua Barat Daya. Kepulauan ini sekarang menjadi tujuan para penyelam yang tertarik akan keindahan pemandangan bawah lautnya. Empat gugusan pulau yang menjadi anggotanya dinamakan menurut empat pulau terbesarnya, yaitu Pulau Waigeo, Pulau Misool, Pulau Salawati, dan Pulau Batanta. Perairan Kepulauan Raja Ampat memiliki sebaran 574 spesies terumbu karang dan 553 jenis ikan karang (bullseye) dan diketahui sebagai kawasan laut terkaya dengan keanekaragaman hayati tertinggi di dunia.")
        )
        wisataList.add(
            Image(R.drawable.pantai_baseg, "Pantai Base-g", "Pantai Base G Jayapura memiliki pemandangan alam yang luar biasa indah, masih alami dan asri. Hamparan pasir putih yang lembut dengan deburan ombak yang tidak terlalu besar menjadikan pantai ini sebagai tempat yang pas bagi Anda yang ingin mencari ketenangan dan melepas segala rasa stres.")
        )
        wisataList.add(
            Image(R.drawable.teletabis, "Bukit Teletubbies", "Bukit Teletubbies Jayapura atau yang sering disebut oleh masyarakat Doyo Lama sebagai Bukit Tungkuwiri merupakan objek wisata yang berlokasi di Kampung Doyo Lama, Waibu, Kabupaten Jayapura Papua.[1] Bukit Tungkuwiri terletak bersebelahan dengan Danau Sentani di kawasan Pegunungan Cycloop. Bukit Tunguwiri atau Bukit Teletubbies ini dapat ditempuh dengan 20 menit perjalanan dari Bandar Udara Sentani.")
        )
        wisataList.add(
            Image(R.drawable.goa_jepang, "Goa Jepang di Biak", "Goa Jepang Biak (juga dikenal sebagai Goa Binsari) adalah situs bersejarah Perang Dunia II di Kabupaten Biak Numfor, Papua. Dulunya, gua alam ini merupakan tempat persembunyian ribuan tentara Jepang. Kini, gua tersebut menjadi destinasi wisata sejarah yang menyimpan sisa-sisa peninggalan perang, termasuk tulang-belulang tentara dan meriam.")
        )

        wisataRecyclerView = findViewById(R.id.myRecyclerView)
        wisataRecyclerView.setHasFixedSize(true)
        wisataRecyclerView.layoutManager = LinearLayoutManager(this)

        wisataAdapter = ImageAdapter(wisataList)
        wisataRecyclerView.adapter = wisataAdapter
        wisataAdapter.onItemClick = {
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("wisata", it)
            startActivity(intent)
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}