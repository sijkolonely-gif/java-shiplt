import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PerishableParcelExpiryTest {

    @Test
    public void shouldNotBeExpiredWhenCurrentDayEqualsDeadline() {
        PerishableParcel p = new PerishableParcel("Пирог", 1, "Москва", 1, 3);
        assertFalse(p.isExpired(4));   // 1 + 3 = 4, 4 >= 4 → не испортилась (граница)
    }

    @Test
    public void shouldBeExpiredWhenCurrentDayAfterDeadline() {
        PerishableParcel p = new PerishableParcel("Пирог", 1, "Москва", 1, 3);
        assertTrue(p.isExpired(5));    // 1 + 3 = 4 < 5 → испортилась
    }

    @Test
    public void shouldNotBeExpiredWhenCurrentDayBeforeDeadline() {
        PerishableParcel p = new PerishableParcel("Пирог", 1, "Москва", 1, 3);
        assertFalse(p.isExpired(2));   // 4 >= 2 → не испортилась
    }
}