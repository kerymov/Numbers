package com.kerymov.numbers.data.di.modules

import android.content.Context
import androidx.room.Room
import com.kerymov.numbers.data.database.NumbersDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideNumbersDatabase(@ApplicationContext context: Context): NumbersDatabase {
        return Room.databaseBuilder(
            context,
            NumbersDatabase::class.java,
            NumbersDatabase.NAME
        ).build()
    }
}