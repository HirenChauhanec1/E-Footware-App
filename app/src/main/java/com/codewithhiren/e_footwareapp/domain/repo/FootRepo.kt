package com.codewithhiren.e_footwareapp.domain.repo

import com.codewithhiren.e_footwareapp.common.NetWorkResponse
import com.codewithhiren.e_footwareapp.data.model.CartItem
import com.codewithhiren.e_footwareapp.data.model.Data
import kotlinx.coroutines.flow.Flow

interface FootRepo {

    fun getData(): Flow<NetWorkResponse<Data>>

    fun addToCart(cartItem: CartItem): Flow<NetWorkResponse<String>>
}