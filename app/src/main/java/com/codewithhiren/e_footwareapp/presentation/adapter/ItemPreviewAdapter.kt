package com.codewithhiren.e_footwareapp.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.codewithhiren.e_footwareapp.R
import com.codewithhiren.e_footwareapp.databinding.AllItemBgBinding

class ItemPreviewAdapter(
    private val clickListener: ItemPreviewAdapterClickListener
) : ListAdapter<String, ItemPreviewAdapter.ItemPreviewViewHolder>(stringDiffUtil) {


    var selectedPosition = 0
    var lastSelectedPosition : Int? = null


    interface ItemPreviewAdapterClickListener{
        fun selectItem(picUrl: String)
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemPreviewViewHolder =
        ItemPreviewViewHolder(AllItemBgBinding.inflate(LayoutInflater.from(parent.context),parent,false))

    override fun onBindViewHolder(holder: ItemPreviewViewHolder, position: Int) {
        holder.setData(getItem(position),position)
    }

    inner class ItemPreviewViewHolder(private val binding: AllItemBgBinding) : RecyclerView.ViewHolder(binding.root) {


        fun setData(item: String, position: Int) {
            binding.apply {
                Glide.with(root.context).load(item).into(ivItem)

                val cardBgColor = if(selectedPosition == position)
                    R.color.blue
                else
                    R.color.lightGrey
                cvMain.setCardBackgroundColor(ContextCompat.getColor(root.context,cardBgColor))

                cvMain.setOnClickListener {

                    lastSelectedPosition = selectedPosition
                    selectedPosition = position

                    notifyItemChanged(selectedPosition)
                    lastSelectedPosition?.let { notifyItemChanged(it) }

                    clickListener.selectItem(item)

                }
            }
        }

    }
}