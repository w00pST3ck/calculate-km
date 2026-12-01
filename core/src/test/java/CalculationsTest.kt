import io.github.w00pst3ck.calculatekm.core.Offer
import io.github.w00pst3ck.calculatekm.core.MotoCosts
import io.github.w00pst3ck.calculatekm.core.costPerKm
import io.github.w00pst3ck.calculatekm.core.grossPerKm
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
}