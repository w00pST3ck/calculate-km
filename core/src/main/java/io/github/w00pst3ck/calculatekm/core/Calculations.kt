package io.github.w00pst3ck.calculatekm.core

data class MotoCosts(
    val fuelPrice: Double,
    val kmPerLiter: Double,
    val upkeepPerKm: Double,
)

data class Offer(
    val value: Double,
    val km: Double,
    val minutes: Int,
    val stops: Int,
)

data class Targets(
    val minPerKm: Double,
    val minPerHour: Double,
    val timeFactor: Double,
)

// MotoCosts -> Double
// Calculates the bike's total cost per km (fuel + upkeep), in R$
fun costPerKm(costs: MotoCosts): Double = costs.fuelPrice / costs.kmPerLiter + costs.upkeepPerKm

// Offer -> Double
// Calculates how much the offer pays per km (gross), in R$
fun grossPerKm(offer: Offer): Double = offer.value / offer.km

// Offer MotoCosts -> Double
// Calculates what is left of the offer after bike costs, in R$
fun netValue(offer: Offer, costs: MotoCosts): Double =  offer.value - offer.km * costPerKm(costs)

// Offer MotoCosts -> Number
// Calculates the net earning per km, in R$
fun netPerKm(offer: Offer, costs: MotoCosts): Double = netValue(offer, costs) / offer.km

// Offer Targets -> Number
// Calculates the real time of the ride, correcting iFood's estimate
fun realMinutes(offer: Offer, targets: Targets): Double = offer.minutes * targets.timeFactor

// Offer MotoCosts Targets -> Number
// Calculates the net earnings per hour, in R$
fun netPerHour(offer: Offer, costs: MotoCosts, targets: Targets): Double = netValue(offer, costs) / (realMinutes(offer, targets) / 60)

