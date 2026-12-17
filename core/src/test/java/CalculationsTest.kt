import io.github.w00pst3ck.calculatekm.core.Offer
import io.github.w00pst3ck.calculatekm.core.MotoCosts
import io.github.w00pst3ck.calculatekm.core.Targets
import io.github.w00pst3ck.calculatekm.core.costPerKm
import io.github.w00pst3ck.calculatekm.core.grossPerKm
import io.github.w00pst3ck.calculatekm.core.netValue
import io.github.w00pst3ck.calculatekm.core.netPerKm
import io.github.w00pst3ck.calculatekm.core.netPerHour
import io.github.w00pst3ck.calculatekm.core.realMinutes
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculationsTest{
    @Test
    fun costPerKm_withMyNumbers() {
        val costs = MotoCosts(fuelPrice = 6.39, kmPerLiter = 40.0, upkeepPerKm = 0.085)
        assertEquals(0.24475,costPerKm(costs), 0.0001)
    }

    @Test
    fun grossPerKm_withMyNumbers() {
        val offer = Offer(value = 12.0, km = 8.0, minutes = 25, stops = 2)
        assertEquals(1.5, grossPerKm(offer), 0.0001)
    }

    @Test
    fun netValue_withMyNumbers() {
        val offer = Offer(value = 12.0, km = 8.0, minutes = 25, stops = 2)
        val costs = MotoCosts(fuelPrice = 6.39, kmPerLiter = 40.0, upkeepPerKm = 0.085)
        val net = netValue(offer, costs)
        assertEquals(10.042, net, 0.0001)
    }

    @Test
    fun netPerKm_withMyNumbers() {
        val offer = Offer(value = 12.0, km = 8.0, minutes = 25, stops = 2)
        val costs = MotoCosts(fuelPrice = 6.39, kmPerLiter = 40.0, upkeepPerKm = 0.085)
        val net = netPerKm(offer, costs)
        assertEquals(1.25525, net, 0.0001)
    }

    @Test
    fun realMinutes_withMyNumbers() {
        val offer = Offer(value = 12.0, km = 8.0, minutes = 25, stops = 2)
        val targets = Targets(minPerKm = 1.5, minPerHour = 30.0, timeFactor = 1.3)
        val minutes = realMinutes(offer, targets)
        assertEquals(32.5, minutes, 0.0001)
    }

    @Test
    fun netPerHour_withMyNumbers() {
        val offer = Offer(value = 12.0, km = 8.0, minutes = 25, stops = 2)
        val costs = MotoCosts(fuelPrice = 6.39, kmPerLiter = 40.0, upkeepPerKm = 0.085)
        val targets = Targets(minPerKm = 1.5, minPerHour = 30.0, timeFactor = 1.3)
        val net = netPerHour(offer, costs, targets)
        assertEquals(18.54, net, 0.001)
    }
}