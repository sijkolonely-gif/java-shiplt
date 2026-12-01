public abstract class Parcel {
    protected final String description;
    protected final int weight;
    protected final String deliveryAddress;
    protected final int sendDay;

    public Parcel(String description, int weight, String deliveryAddress, int sendDay) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
    }

    // ШАБЛОННЫЙ МЕТОД: скелет одинаков, шаг getBaseCost() — разный
    public int calculateDeliveryCost() {
        return weight * getBaseCost();
    }

    // Абстрактный шаг — каждый наследник реализует по-своему
    protected abstract int getBaseCost();

    // Общая реализация упаковки — наследники могут переопределить
    public void packageItem() {
        System.out.println("Посылка <<" + description + ">> упакована");
    }

    // Общая реализация доставки — одинакова для всех
    public void deliver() {
        System.out.println("Посылка <<" + description + ">> доставлена по адресу " + deliveryAddress);
    }

    // Геттеры (нужны для коробки и тестов)
    public String getDescription() { return description; }
    public int getWeight() { return weight; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public int getSendDay() { return sendDay; }
}