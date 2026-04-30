package com.codewithhiren.e_footwareapp.common

sealed class NetWorkResponse<T>  {

    data class Success<T>(val data:T) : NetWorkResponse<T>()
    data class Error<T>(val error: String) : NetWorkResponse<T>()
    class Loading<T> : NetWorkResponse<T>()

}