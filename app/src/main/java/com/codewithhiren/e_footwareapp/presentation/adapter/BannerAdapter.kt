package com.codewithhiren.e_footwareapp.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.codewithhiren.e_footwareapp.databinding.BannerRvItemBinding
import javax.inject.Inject

class BannerAdapter @Inject constructor() :
    ListAdapter<String, BannerAdapter.BannerViewHolder>(stringDiffUtil) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        BannerViewHolder(BannerRvItemBinding.inflate(LayoutInflater.from(parent.context),parent,false))

    override fun onBindViewHolder(holder: BannerViewHolder, position: Int) {
        holder.setData(getItem(position))
    }

    class BannerViewHolder(private val binding: BannerRvItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun setData(picUrl : String){
            Glide.with(binding.ivBanner).load(picUrl).into(binding.ivBanner)
        }
    }
}

val stringDiffUtil = object : DiffUtil.ItemCallback<String>(){
    override fun areItemsTheSame(oldItem: String, newItem: String) = oldItem == newItem
    override fun areContentsTheSame(oldItem: String, newItem: String) = oldItem == newItem
}