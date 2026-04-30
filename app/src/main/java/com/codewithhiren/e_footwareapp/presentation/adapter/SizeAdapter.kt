package com.codewithhiren.e_footwareapp.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.codewithhiren.e_footwareapp.R
import com.codewithhiren.e_footwareapp.databinding.SizeRvItemBinding

class SizeAdapter(
    private val clickListener: SizeClickListener
) : ListAdapter<String, SizeAdapter.SizeViewHolder>(stringDiffUtil) {

    var selectedPosition : Int? = null
    var lastSelectedPosition : Int? = null


    interface SizeClickListener{
        fun selectSize(size: String)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        SizeViewHolder(SizeRvItemBinding.inflate(LayoutInflater.from(parent.context),parent,false))

    override fun onBindViewHolder(holder: SizeViewHolder, position: Int ) {

        holder.setData(getItem(position),position)
    }


    inner class SizeViewHolder(private val binding : SizeRvItemBinding) : RecyclerView.ViewHolder(binding.root) {

        fun setData(item: String, position: Int) {

            binding.apply {
                tvSize.text = item

                if(selectedPosition == position){
                    tvSize.setTextColor(ContextCompat.getColor(root.context, R.color.white))
                    cvBg.setCardBackgroundColor(ContextCompat.getColor(root.context,R.color.blue))
                }
                else{
                    tvSize.setTextColor(ContextCompat.getColor(root.context, R.color.black))
                    cvBg.setCardBackgroundColor(ContextCompat.getColor(root.context,R.color.white))
                }

                cvStroke.setOnClickListener {

                    clickListener.selectSize(item)

                    lastSelectedPosition = selectedPosition
                    selectedPosition = position

                    selectedPosition?.let { notifyItemChanged(it) }
                    lastSelectedPosition?.let { notifyItemChanged(it) }

                }
            }
        }

    }
}