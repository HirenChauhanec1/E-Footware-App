package com.codewithhiren.e_footwareapp.presentation.fragment

import android.graphics.Paint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.codewithhiren.e_footwareapp.common.NetWorkResponse
import com.codewithhiren.e_footwareapp.common.hide
import com.codewithhiren.e_footwareapp.common.hideBottomNav
import com.codewithhiren.e_footwareapp.common.show
import com.codewithhiren.e_footwareapp.common.showToast
import com.codewithhiren.e_footwareapp.data.model.CartItem
import com.codewithhiren.e_footwareapp.databinding.FragmentDetailsBinding
import com.codewithhiren.e_footwareapp.presentation.adapter.ColorAdapter
import com.codewithhiren.e_footwareapp.presentation.adapter.ItemPreviewAdapter
import com.codewithhiren.e_footwareapp.presentation.adapter.SizeAdapter
import com.codewithhiren.e_footwareapp.presentation.viewmodel.CartViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DetailsFragment : Fragment() {

    var nullBinding: FragmentDetailsBinding? = null
    val binding get() = nullBinding!!

    val args: DetailsFragmentArgs by navArgs()

    var cartItem = CartItem()

    val cartViewModel: CartViewModel by viewModels()

    val clickListener = object : ItemPreviewAdapter.ItemPreviewAdapterClickListener {
        override fun selectItem(picUrl: String) {
            cartItem.picUrl = picUrl
            Glide.with(requireContext()).load(picUrl).into(binding.ivItem)
        }
    }
    val itemPreviewAdapter by lazy { ItemPreviewAdapter(clickListener) }

    val sizeClickListener = object : SizeAdapter.SizeClickListener {
        override fun selectSize(size: String) {
            cartItem.size = size
        }
    }
    val sizeAdapter by lazy { SizeAdapter(sizeClickListener) }

    val colorClickListener = object : ColorAdapter.ColorClickListeners {
        override fun selectColor(color: String) {
            cartItem.color = color
        }
    }
    val colorAdapter by lazy { ColorAdapter(colorClickListener) }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        hideBottomNav()
        nullBinding = FragmentDetailsBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        cartItem = cartItem.copy(picUrl = args.item.picUrl[0], quantity = 1)

        setData()
        setClickListeners()
        setPicListRvData()
        setColorRvData()
        setSizeRvData()
    }

    private fun setSizeRvData() {
        binding.rvSize.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            setHasFixedSize(true)
            adapter = sizeAdapter
            sizeAdapter.submitList(args.item.size)
        }
    }

    private fun setColorRvData() {
        binding.rvColor.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            setHasFixedSize(true)
            adapter = colorAdapter
            colorAdapter.submitList(args.item.color)
        }
    }

    private fun setPicListRvData() {
        binding.apply {
            rvPicList.apply {
                layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
                setHasFixedSize(true)
                adapter = itemPreviewAdapter
                itemPreviewAdapter.submitList(args.item.picUrl)
            }
        }
    }

    private fun setClickListeners() {
        binding.apply {
            tvPlus.setOnClickListener {
                binding.tvQuantity.text = "${++cartItem.quantity}"
                updateTotalPrice()
            }
            tvMinus.setOnClickListener {
                if (cartItem.quantity > 1) {
                    binding.tvQuantity.text = "${--cartItem.quantity}"
                    updateTotalPrice()
                }
            }
            ivBackBtn.setOnClickListener { findNavController().navigateUp() }
            btnBuyNow.setOnClickListener { addToCart() }
        }
    }

    private fun addToCart() {


        when {
            cartItem.color == "" -> showToast("Select Color")
            cartItem.size == "" -> showToast("Select Size")
            else -> {
                args.item.apply {
                    cartItem = cartItem.copy(
                        title = title,
                        itemPrice = price,
                        totalPrice = (price * cartItem.quantity)
                    )
                }
                binding.apply {
                    lifecycleScope.launch {
                        cartViewModel.addToCart(cartItem).collect {
                            pbCart.hide()
                            when (it) {
                                is NetWorkResponse.Success -> {
                                    showToast(it.data)
                                    findNavController().navigateUp()
                                }

                                is NetWorkResponse.Error -> showToast(it.error)
                                is NetWorkResponse.Loading -> pbCart.show()
                            }
                        }
                    }
                }
            }
        }


    }

    private fun setData() {
        binding.apply {
            args.item.apply {
                Glide.with(requireContext()).load(picUrl.firstOrNull()).into(ivItem)
                tvTitle.text = title
                tvPrice.text = "$$price"
                tvOldPrice.text = "$$oldPrice"
                tvOldPrice.paintFlags = tvPrice.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                tvRating.text = rating.toString()
                tvDescription.text = description

                updateTotalPrice()
            }
        }
    }

    private fun updateTotalPrice() {
        binding.tvTotal.text = "$${args.item.price * cartItem.quantity}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        nullBinding = null
    }


}