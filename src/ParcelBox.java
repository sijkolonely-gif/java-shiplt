import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private final int maxWeight;
    private final List<T> parcels = new ArrayList<>();
    private int currentWeight = 0;

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public boolean addParcel(T parcel) {
        if (currentWeight + parcel.getWeight() > maxWeight) {
            System.out.println("Предупреждение: превышен максимальный вес коробки! Посылка <<"
                    + parcel.getDescription() + ">> не добавлена.");
            return false;   // ← сообщаем: НЕ добавлена
        }
        parcels.add(parcel);
        currentWeight += parcel.getWeight();
        return true;        // ← сообщаем: добавлена
    }

    public List<T> getAllParcels() {
        return List.copyOf(parcels);
    }
}