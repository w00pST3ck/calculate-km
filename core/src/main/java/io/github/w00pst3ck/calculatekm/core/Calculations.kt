package io.github.w00pst3ck.calculatekm.core

data class MotoCosts(
    val fuelPrice: Double,
    val kmPerLiter: Double,
    val upkeepPerKm: Double,
)

// MotoCosts -> Double
// Calculates the bike's total cost per km (fuel + upkeep), in R$
fun costPerKm(costs: MotoCosts): Double = costs.fuelPrice / costs.kmPerLiter + costs.upkeepPerKm