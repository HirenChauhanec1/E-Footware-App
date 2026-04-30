package com.codewithhiren.e_footwareapp.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.codewithhiren.e_footwareapp.R
import com.codewithhiren.e_footwareapp.data.model.Item
import com.codewithhiren.e_footwareapp.databinding.ItemRvItemBinding
import javax.inject.Inject

class ItemAdapter @Inject constructor(
    private val itemClickListener: ItemClickListener
) : ListAdapter<Item, ItemAdapter.ItemViewHolder>(itemDiffUtil) {

    interface ItemClickListener {
        fun moveToDetails(item: Item)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ItemViewHolder(ItemRvItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        holder.setData(getItem(position))
    }


    inner class ItemViewHolder(private val binding: ItemRvItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun setData(item: Item) {
            binding.apply {
                item.apply {
                    Glide.with(ivItem).load(picUrl[0]).into(ivItem)
                    tvPrice.text = "$ $price"
                    tvRating.text = rating.toString()
                    tvTitle.text = title
                }
                cvItem.setOnClickListener {
                    itemClickListener.moveToDetails(item)
                }
            }
        }
    }
}

val itemDiffUtil = object : DiffUtil.ItemCallback<Item>() {
    override fun areItemsTheSame(oldItem: Item, newItem: Item) = oldItem == newItem
    override fun areContentsTheSame(oldItem: Item, newItem: Item) = oldItem == newItem
}