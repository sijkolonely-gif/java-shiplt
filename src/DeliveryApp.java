import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> trackables = new ArrayList<>();

    // Три типизированные коробки с разумными лимитами
    private static final ParcelBox<StandardParcel> standardBox = new ParcelBox<>(100);
    private static final ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(50);
    private static final ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(70);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1: addParcel(); break;
                case 2: sendParcels(); break;
                case 3: calculateCosts(); break;
                case 4: reportTrackables(); break;
                case 5: showBoxContents(); break;   // ← новое
                case 0: running = false; break;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Обновить статус отслеживаемых отправлений");
        System.out.println("5 — Показать содержимое коробки");   // ← новое
        System.out.println("0 — Завершить");
    }

    private static void addParcel() {
        System.out.println("Тип посылки: 1 — стандартная, 2 — хрупкая, 3 — скоропортящаяся");
        int type = Integer.parseInt(scanner.nextLine());

        System.out.println("Описание:");
        String description = scanner.nextLine();
        System.out.println("Вес:");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.println("Адрес назначения:");
        String address = scanner.nextLine();
        System.out.println("День отправки:");
        int sendDay = Integer.parseInt(scanner.nextLine());

        switch (type) {
            case 1: {
                StandardParcel p = new StandardParcel(description, weight, address, sendDay);
                if (standardBox.addParcel(p)) {   // ← сначала в коробку
                    allParcels.add(p);            // ← только если добавлена
                }
                break;
            }
            case 2: {
                FragileParcel p = new FragileParcel(description, weight, address, sendDay);
                if (fragileBox.addParcel(p)) {    // ← сначала в коробку
                    allParcels.add(p);
                    trackables.add(p);            // ← трекинг только если в коробке
                }
                break;
            }
            case 3: {
                System.out.println("Срок хранения (дней):");
                int timeToLive = Integer.parseInt(scanner.nextLine());
                PerishableParcel p = new PerishableParcel(description, weight, address, sendDay, timeToLive);
                if (perishableBox.addParcel(p)) { // ← сначала в коробку
                    allParcels.add(p);
                }
                break;
            }
            default:
                System.out.println("Неверный тип посылки.");
        }
    }

    private static void sendParcels() {
        if (allParcels.isEmpty()) {
            System.out.println("Нет посылок для отправки.");
            return;
        }
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        if (allParcels.isEmpty()) {
            System.out.println("Нет посылок — стоимость доставки: 0");
            return;
        }
        int totalCost = 0;
        for (Parcel parcel : allParcels) {
            totalCost += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки: " + totalCost);
    }

    private static void reportTrackables() {
        if (trackables.isEmpty()) {
            System.out.println("Нет отправлений, поддерживающих трекинг.");
            return;
        }
        System.out.println("Введите новое местоположение:");
        String newLocation = scanner.nextLine();
        for (Trackable trackable : trackables) {
            trackable.reportStatus(newLocation);
        }
    }

    private static void showBoxContents() {
        System.out.println("Тип коробки: 1 — стандартная, 2 — хрупкая, 3 — скоропортящаяся");
        int type = Integer.parseInt(scanner.nextLine());

        List<? extends Parcel> parcels;
        String boxName;
        switch (type) {
            case 1:
                parcels = standardBox.getAllParcels();
                boxName = "стандартных";
                break;
            case 2:
                parcels = fragileBox.getAllParcels();
                boxName = "хрупких";
                break;
            case 3:
                parcels = perishableBox.getAllParcels();
                boxName = "скоропортящихся";
                break;
            default:
                System.out.println("Неверный тип коробки.");
                return;
        }

        if (parcels.isEmpty()) {
            System.out.println("Коробка " + boxName + " посылок пуста.");
            return;
        }
        System.out.println("Содержимое коробки " + boxName + " посылок:");
        for (Parcel parcel : parcels) {
            System.out.println("- " + parcel.getDescription());
        }
    }
}