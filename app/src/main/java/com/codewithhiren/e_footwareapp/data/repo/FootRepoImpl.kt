package com.codewithhiren.e_footwareapp.data.repo

import com.codewithhiren.e_footwareapp.common.Collection
import com.codewithhiren.e_footwareapp.common.NetWorkResponse
import com.codewithhiren.e_footwareapp.data.model.CartItem
import com.codewithhiren.e_footwareapp.data.model.Data
import com.codewithhiren.e_footwareapp.domain.repo.FootRepo
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject


class FootRepoImpl @Inject constructor(private val firestore: FirebaseFirestore) : FootRepo {

    override fun getData(): Flow<NetWorkResponse<Data>> =
        callbackFlow {

            trySend(NetWorkResponse.Loading())

            firestore.collection(Collection.EFootwareApp.collectionName)
                .document(Collection.EFootwareApp.Document.Data.documentName)
                .get()
                .addOnSuccessListener { documentSnapshot ->
                    documentSnapshot.toObject(Data::class.java)?.let {
                        trySend(NetWorkResponse.Success(it))
                    }
                }
                .addOnFailureListener {
                    trySend(NetWorkResponse.Error(it.localizedMessage ?: "Something went wrong"))
                }

            awaitClose { close() }

        }

    override fun addToCart(cartItem: CartItem): Flow<NetWorkResponse<String>> =
        callbackFlow {
            trySend(NetWorkResponse.Loading())

            firestore.collection(Collection.EFootwareApp.collectionName)
                .document(Collection.EFootwareApp.Document.Cart.documentName)
                .set(cartItem)
                .addOnSuccessListener {
                    trySend(NetWorkResponse.Success("item added to Cart"))
                }
                .addOnFailureListener {
                    trySend(NetWorkResponse.Error(it.localizedMessage ?: "Something went wrong!!"))
                }

            awaitClose { }
        }

}