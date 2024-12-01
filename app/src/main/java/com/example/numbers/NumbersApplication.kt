package com.example.numbers

import android.app.Application
import androidx.room.Room
import com.example.numbers.data.dataSource.RetrofitDataSource
import com.example.numbers.data.dataSource.RoomDataSource
import com.example.numbers.data.database.NumbersDatabase
import com.example.numbers.data.network.NumbersApi
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class NumbersApplication : Application()