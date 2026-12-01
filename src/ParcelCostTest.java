import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ParcelCostTest {

    @Test
    public void shouldCalculateStandardParcelCost() {
        StandardParcel p = new StandardParcel("Книга", 10, "Москва", 1);
        assertEquals(20, p.calculateDeliveryCost());   // 10 * 2
    }

    @Test
    public void shouldCalculateFragileParcelCost() {
        FragileParcel p = new FragileParcel("Ваза", 5, "СПб", 1);
        assertEquals(20, p.calculateDeliveryCost());   // 5 * 4
    }

    @Test
    public void shouldCalculatePerishableParcelCost() {
        PerishableParcel p = new PerishableParcel("Пирог", 3, "Казань", 1, 2);
        assertEquals(9, p.calculateDeliveryCost());    // 3 * 3
    }

    @Test
    public void shouldCalculateZeroCostForZeroWeight() {
        StandardParcel p = new StandardParcel("Пусто", 0, "Москва", 1);
        assertEquals(0, p.calculateDeliveryCost());    // граница: 0 * 2 = 0
    }
}