package com.codewithhiren.e_footwareapp.common




sealed class Collection(val collectionName : String){

    data object EFootwareApp : Collection( "E-Footware App"){
        enum class Document(val documentName: String){
            Data("Data"),
            Cart("Cart")
        }
    }
}