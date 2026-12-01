import io.github.w00pst3ck.calculatekm.core.MotoCosts
import io.github.w00pst3ck.calculatekm.core.costPerKm
import org.junit.Assert.assertEquals
import org.junit.Test

class CalculationsTest{
    @Test
    fun costPerKm_withMyNumbers() {
        val costs = MotoCosts(fuelPrice = 6.39, kmPerLiter = 40.0, upkeepPerKm = 0.085)
        assertEquals(0.24475,costPerKm(costs), 0.0001)
    }
}