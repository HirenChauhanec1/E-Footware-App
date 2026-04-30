package com.codewithhiren.e_footwareapp.data.di

import com.codewithhiren.e_footwareapp.data.repo.FootRepoImpl
import com.codewithhiren.e_footwareapp.domain.repo.FootRepo
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import javax.inject.Singleton


@InstallIn(SingletonComponent::class)
@Module
abstract class AppModule {

    companion object {

        @Singleton
        @Provides
        fun getFireStore() : FirebaseFirestore = Firebase.firestore

        @Provides
        fun getDispatcher() : CoroutineDispatcher = Dispatchers.IO

    }

    @Singleton
    @Binds
    abstract fun getFootRepo(footRepoImpl: FootRepoImpl) : FootRepo

}