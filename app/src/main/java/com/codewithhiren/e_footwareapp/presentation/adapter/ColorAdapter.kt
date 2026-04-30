package com.codewithhiren.e_footwareapp.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.graphics.toColorInt
import androidx.core.view.isVisible
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codewithhiren.e_footwareapp.databinding.ColorRvItemBinding
import jakarta.inject.Inject

class ColorAdapter @Inject constructor(
    private val clickListeners: ColorClickListeners
) : ListAdapter<String, ColorAdapter.ColorViewHolder>(stringDiffUtil) {


    var selectedPosition : Int? = null
    var lastSelectedPosition : Int? = null


    interface ColorClickListeners{
        fun selectColor(color: String)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ColorViewHolder(ColorRvItemBinding.inflate(LayoutInflater.from(parent.context),parent,false))

    override fun onBindViewHolder(holder: ColorViewHolder, position: Int) {
        holder.setData(getItem(position),position)
    }


    inner class ColorViewHolder(private val binding: ColorRvItemBinding) : RecyclerView.ViewHolder(binding.root) {

        fun setData(item: String, position: Int) {

            binding.apply {
                cvColor.setCardBackgroundColor(item.toColorInt())

                cvStroke.isVisible = selectedPosition == position

                cvColor.setOnClickListener {

                    clickListeners.selectColor(item)

                    lastSelectedPosition = selectedPosition
                    selectedPosition = position

                    selectedPosition?.let { notifyItemChanged(it) }
                    lastSelectedPosition?.let { notifyItemChanged(it) }

                }

            }

        }

    }
}