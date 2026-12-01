package com.kerymov.numbers.data.repository

import android.util.Log
import com.kerymov.numbers.data.dataSource.RetrofitDataSource
import com.kerymov.numbers.data.dataSource.RoomDataSource
import com.kerymov.numbers.data.database.FactEntity
import com.kerymov.numbers.data.mappers.mapToEntity
import com.kerymov.numbers.data.mappers.mapToFact
import com.kerymov.numbers.data.models.Fact
import com.kerymov.numbers.data.network.NetworkResult
import com.kerymov.numbers.data.network.models.FactResponse
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FactsRepository @Inject constructor(
    private val roomDataSource: RoomDataSource,
    private val retrofitDataSource: RetrofitDataSource
) {

    suspend fun getFactAboutNumber(number: Long) {
        val result = retrofitDataSource.getFactAboutNumber(number)
        handleNetworkResult(result)
    }

    suspend fun getFactAboutRandomNumber() {
        val result = retrofitDataSource.getFactAboutRandomNumber()
        handleNetworkResult(result)
    }

    fun getAllFacts(): Flow<List<Fact>> {
        return roomDataSource.getAllFacts()
            .map { facts ->
                facts.map { it.mapToFact() }
            }
    }

    private suspend fun handleNetworkResult(result: NetworkResult<FactResponse>) {
        when (result) {
            is NetworkResult.Success -> {
                val factResponse = result.data
                saveFact(fact = factResponse.mapToEntity())
            }
            is NetworkResult.Error -> {
                Log.e("Network", "Network exception: ${result.e.message}")
                throw result.e
            }
        }
    }

    private suspend fun saveFact(fact: FactEntity) {
        roomDataSource.insertFact(fact)
    }
}