package de.syntax_institut.theveggieapp.data.remote

import de.syntax_institut.theveggieapp.data.VeggieMeal

data class VeggieMealsResponse(
    val meals: List<VeggieMeal>
)