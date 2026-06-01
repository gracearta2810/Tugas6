package com.example.recyclerviewintent

import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater

class ImageAdapter(private val wisataList: ArrayList<Image>)
    : RecyclerView.Adapter<ImageAdapter.ImageViewHolder>() {

    var onItemClick: ((Image) -> Unit)? = null

    class ImageViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val imageView: ImageView =
            itemView.findViewById(R.id._image)

        val imageTitle: TextView =
            itemView.findViewById(R.id._imageTitle)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ImageViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_image, parent, false)

        return ImageViewHolder(view)
    }

    override fun getItemCount(): Int {
        return wisataList.size
    }

    override fun onBindViewHolder(
        holder: ImageViewHolder,
        position: Int
    ) {

        val wisata = wisataList[position]

        holder.imageView.setImageResource(
            wisata.imageSource
        )

        holder.imageTitle.text =
            wisata.imageTitle

        holder.itemView.setOnClickListener {
            onItemClick?.invoke(wisata)
        }
    }
}