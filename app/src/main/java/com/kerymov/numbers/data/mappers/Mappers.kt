package com.kerymov.numbers.data.mappers

import com.kerymov.numbers.data.database.FactEntity
import com.kerymov.numbers.data.models.Fact
import com.kerymov.numbers.data.network.models.FactResponse

fun FactEntity.mapToFact(): Fact {
    return Fact(
        id = this.id,
        number = this.number,
        text = this.text,
        found = this.found
    )
}

fun FactResponse.mapToEntity(): FactEntity {
    return FactEntity(
        number = this.number,
        text = this.text,
        found = this.found
    )
}