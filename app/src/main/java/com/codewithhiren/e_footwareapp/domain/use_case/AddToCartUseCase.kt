package com.codewithhiren.e_footwareapp.domain.use_case

import com.codewithhiren.e_footwareapp.data.model.CartItem
import com.codewithhiren.e_footwareapp.domain.repo.FootRepo
import javax.inject.Inject


class AddToCartUseCase @Inject constructor(private val footRepo: FootRepo){

    operator fun invoke(cartItem: CartItem) = footRepo.addToCart(cartItem)

}