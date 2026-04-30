package com.codewithhiren.e_footwareapp.data.model

import androidx.recyclerview.widget.DiffUtil
import java.io.Serializable

data class Data(
    val Banner: List<String>  ,
    val Category: List<CategoryItem> ,
    val Items: List<Item>
){
    constructor() : this(emptyList(),emptyList(),emptyList())
}

data class CategoryItem(
    val id: Int,
    val picUrl: String,
    val title: String
){
    constructor() :this(0,"","")
    companion object{
        val categoryItemDiffUtil = object : DiffUtil.ItemCallback<CategoryItem>() {
            override fun areItemsTheSame(oldItem: CategoryItem, newItem: CategoryItem) =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: CategoryItem, newItem: CategoryItem) =
                oldItem == newItem
        }
    }
}


data class Item(
    val color: List<String>,
    val description: String,
    val oldPrice: Float,
    val picUrl: List<String>,
    val price: Int,
    val rating: Float,
    val size: List<String>,
    val title: String
) : Serializable {
    constructor() : this(
        emptyList(),"",0.0f,emptyList(),0,0.0f,emptyList(),""
    )
}

data class CartItem(
    var picUrl : String,
    var title: String,
    var itemPrice: Int,
    var quantity: Int,
    var color: String,
    var size: String,
    var totalPrice: Int
){
    constructor() : this("","",0,0,"","",0)
}