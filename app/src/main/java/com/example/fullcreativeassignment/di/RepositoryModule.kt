package com.example.fullcreativeassignment.di

import com.example.fullcreativeassignment.data.api.EventBookingApiService
import com.example.fullcreativeassignment.data.repo.EventRepositoryImpl
import com.example.fullcreativeassignment.domain.EventRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    fun provideEventRepository(eventRepositoryImpl: EventRepositoryImpl): EventRepository = eventRepositoryImpl
}