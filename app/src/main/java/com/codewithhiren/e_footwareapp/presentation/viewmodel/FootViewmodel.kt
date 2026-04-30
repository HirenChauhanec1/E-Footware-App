package com.codewithhiren.e_footwareapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codewithhiren.e_footwareapp.common.NetWorkResponse
import com.codewithhiren.e_footwareapp.data.model.Data
import com.codewithhiren.e_footwareapp.domain.use_case.GetDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class FootViewmodel @Inject constructor(
    private val getDataUseCase: GetDataUseCase,
    dispatchIO: CoroutineDispatcher
) : ViewModel() {


    var data = MutableStateFlow<NetWorkResponse<Data>>(NetWorkResponse.Loading())
        private set

    init {
        viewModelScope.launch(dispatchIO) {
            getDataUseCase.invoke().collect {
                    data.emit(it)
            }
        }
    }

}