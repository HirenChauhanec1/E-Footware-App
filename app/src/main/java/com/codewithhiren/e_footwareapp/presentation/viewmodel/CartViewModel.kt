package com.codewithhiren.e_footwareapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.codewithhiren.e_footwareapp.data.model.CartItem
import com.codewithhiren.e_footwareapp.domain.use_case.AddToCartUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject


@HiltViewModel
class CartViewModel @Inject constructor(private val addToCartUseCase: AddToCartUseCase) : ViewModel() {


    fun addToCart(cartItem: CartItem) = addToCartUseCase.invoke(cartItem)


}