package com.codewithhiren.e_footwareapp.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.codewithhiren.e_footwareapp.R
import com.codewithhiren.e_footwareapp.data.model.CategoryItem
import com.codewithhiren.e_footwareapp.databinding.CategotyRvItemBinding
import javax.inject.Inject

class CategoryAdapter @Inject constructor() :
    ListAdapter<CategoryItem, CategoryAdapter.CategoryViewHolder>(CategoryItem.categoryItemDiffUtil) {

    var selected: Int? = null
    var lastSelected: Int? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        CategoryViewHolder(CategotyRvItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.setData(getItem(position), position)
    }

    inner class CategoryViewHolder(private val binding: CategotyRvItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun setData(categoryItem: CategoryItem, position: Int) {

            binding.apply {
                Glide.with(ivCategory).load(categoryItem.picUrl).into(ivCategory)

                val color = if (selected == position)
                    listOf(R.color.blue, R.color.white)
                else
                    listOf(R.color.lightGrey, R.color.black)

                ivCategory.setBackgroundColor(ContextCompat.getColor(root.context, color[0]))
                ivCategory.setColorFilter(ContextCompat.getColor(root.context, color[1]))


                binding.ivCategory.setOnClickListener {

                    lastSelected = selected
                    selected = position

                    selected?.let { notifyItemChanged(it) }
                    lastSelected?.let { notifyItemChanged(it) }

                }
            }
        }

    }
}

