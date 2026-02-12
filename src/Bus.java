public class Bus implements IVehicle {
    private int passengers;
    private String route;

    public Bus(int passengers, String route) {
        this.passengers = passengers;
        this.route = route;
    }

    @Override
    public void drive() {
        System.out.println("Автобус на маршруте " + route + " перевозит " + passengers + " пассажиров.");
    }

    @Override
    public void refuel() {
        System.out.println("Заправка автобуса.");
    }
}
