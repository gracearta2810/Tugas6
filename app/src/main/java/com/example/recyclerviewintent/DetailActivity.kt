package com.example.recyclerviewintent

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        val wisata = intent.getParcelableExtra<Image>("wisata")

        if (wisata != null) {

            val imageView : ImageView =
                findViewById(R.id.imgDetail)

            val textViewTitle : TextView =
                findViewById(R.id.txtTitleDetail)

            val textViewDesc : TextView =
                findViewById(R.id.txtDescDetail)

            imageView.setImageResource(
                wisata.imageSource
            )

            textViewTitle.text =
                wisata.imageTitle

            textViewDesc.text =
                wisata.imageDes
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
    }
}