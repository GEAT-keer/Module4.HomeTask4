import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Выберите тип транспорта:");
        System.out.println("1 - Автомобиль");
        System.out.println("2 - Мотоцикл");
        System.out.println("3 - Грузовик");
        System.out.println("4 - Автобус");

        int choice = sc.nextInt();
        VehicleFactory factory = null;

        switch(choice) {
            case 1:
                System.out.println("Введите марку: ");
                String brand = sc.next();
                System.out.println("Введите модель: ");
                String model = sc.next();
                System.out.println("Введите тип топлива: ");
                String fuel = sc.next();

                factory = new CarFactory(brand, model, fuel);
                break;
            case 2:
                System.out.println("Введите тип мотоцикла: ");
                String type = sc.next();
                System.out.println("Введите объем двигателя: ");
                int volume = sc.nextInt();

                factory = new MotorcycleFactory(type, volume);
                break;
            case 3:
                System.out.println("Введите грузоподъемность (кг): ");
                int capacity = sc.nextInt();
                System.out.println("Введите количество осей: ");
                int axles = sc.nextInt();

                factory = new TruckFactory(capacity, axles);
                break;
            case 4:
                System.out.println("Введите количество пассажиров: ");
                int passengers = sc.nextInt();
                System.out.println("Введите маршрут: ");
                String route = sc.next();

                factory = new BusFactory(passengers, route);
                break;
            default:
                System.out.println("Ошибка выбора!");
                return;
        }

        IVehicle vehicle = factory.createVehicle();

        vehicle.drive();
        vehicle.refuel();

        sc.close();

    }
}
