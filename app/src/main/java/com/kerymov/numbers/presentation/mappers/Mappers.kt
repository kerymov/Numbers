package com.kerymov.numbers.presentation.mappers

import com.kerymov.numbers.data.models.Fact
import com.kerymov.numbers.presentation.ui.models.FactUi

fun Fact.mapToFactUi(): FactUi {
    return FactUi(
        id = this.id,
        number = this.number,
        text = this.text,
        found = this.found
    )
}