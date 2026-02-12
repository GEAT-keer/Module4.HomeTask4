public class BusFactory extends VehicleFactory {
    private int passengers;
    private String route;

    public BusFactory(int passengers, String route) {
        this.passengers = passengers;
        this.route = route;
    }

    @Override
    public IVehicle createVehicle() {
        return new Bus(passengers, route);
    }
}
