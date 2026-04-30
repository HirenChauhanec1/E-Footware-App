package com.codewithhiren.e_footwareapp.presentation.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.codewithhiren.e_footwareapp.common.NetWorkResponse
import com.codewithhiren.e_footwareapp.common.hide
import com.codewithhiren.e_footwareapp.common.showBottomNav
import com.codewithhiren.e_footwareapp.common.show
import com.codewithhiren.e_footwareapp.common.showToast
import com.codewithhiren.e_footwareapp.data.model.Item
import com.codewithhiren.e_footwareapp.databinding.FragmentDashboardBinding
import com.codewithhiren.e_footwareapp.presentation.adapter.BannerAdapter
import com.codewithhiren.e_footwareapp.presentation.adapter.CategoryAdapter
import com.codewithhiren.e_footwareapp.presentation.adapter.ItemAdapter
import com.codewithhiren.e_footwareapp.presentation.viewmodel.FootViewmodel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class DashboardFragment : Fragment() {

    var nullBinding: FragmentDashboardBinding? = null
    val binding get() = nullBinding!!
    val footViewModel: FootViewmodel by viewModels()

    @Inject
    lateinit var categoryAdapter: CategoryAdapter

    @Inject
    lateinit var bannerAdapter: BannerAdapter


    val itemClickListener = object : ItemAdapter.ItemClickListener{
        override fun moveToDetails(item: Item) {
            this@DashboardFragment.findNavController().navigate(DashboardFragmentDirections.actionDashboardFragmentToDetailsFragment(item))
        }

    }
    val itemAdapter by lazy { ItemAdapter(itemClickListener) }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        showBottomNav()
        nullBinding = FragmentDashboardBinding.inflate(layoutInflater)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setRv()
        setObserver()

    }

    private fun setRv() {
        binding.apply {
            rvBrand.apply {
                layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
                setHasFixedSize(true)
            }
            rvRecommendation.apply {
                layoutManager = GridLayoutManager(requireContext(), 2)
                setHasFixedSize(true)
            }
        }
    }

    private fun setObserver() {
        binding.apply {
            lifecycleScope.launch {
                footViewModel.data.collect {
                    pb.hide()
                    when (it) {
                        is NetWorkResponse.Success -> {
                            it.data.apply {

                                scrollView.show()

                                rvBrand.adapter = categoryAdapter
                                categoryAdapter.submitList(Category)

                                vpBanner.adapter = bannerAdapter
                                bannerAdapter.submitList(Banner)
                                dotsIndicator.attachTo(vpBanner)

                                rvRecommendation.adapter = itemAdapter
                                itemAdapter.submitList(Items)
                            }
                        }

                        is NetWorkResponse.Error -> showToast(it.error)
                        is NetWorkResponse.Loading -> pb.show()
                    }
                }
            }
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        nullBinding = null
    }

}