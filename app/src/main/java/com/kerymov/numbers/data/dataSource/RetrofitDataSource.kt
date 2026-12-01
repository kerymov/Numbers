package com.kerymov.numbers.data.dataSource

import com.kerymov.numbers.data.network.NetworkResult
import com.kerymov.numbers.data.network.NumbersApi
import com.kerymov.numbers.data.network.handleApi
import com.kerymov.numbers.data.network.models.FactResponse
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RetrofitDataSource @Inject constructor(
    private val api: NumbersApi
) {

    suspend fun getFactAboutNumber(number: Long): NetworkResult<FactResponse> {
        return handleApi { api.getFactAboutNumber(number) }
    }

    suspend fun getFactAboutRandomNumber(): NetworkResult<FactResponse> {
        return handleApi { api.getFactAboutRandomNumber() }
    }
}