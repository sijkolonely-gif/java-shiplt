import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ParcelBoxTest {

    @Test
    public void shouldAddParcelWhenWeightNotExceeded() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        StandardParcel p = new StandardParcel("Книга", 5, "Москва", 1);
        box.addParcel(p);
        assertEquals(1, box.getAllParcels().size());
    }

    @Test
    public void shouldNotAddParcelWhenWeightExceeded() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        StandardParcel p = new StandardParcel("Тяжёлая книга", 15, "Москва", 1);
        box.addParcel(p);
        assertEquals(0, box.getAllParcels().size());
    }

    @Test
    public void shouldAddParcelWhenWeightExactlyEqualsMax() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        StandardParcel p = new StandardParcel("Ровно 10", 10, "Москва", 1);
        box.addParcel(p);
        assertEquals(1, box.getAllParcels().size());   // граница: 10 <= 10 → добавляется
    }
}