package subsystem;

public class CarRentalService {
    public CarOption[] searchCars(String criteria) {
        System.out.println("Searching cars...");
        return new CarOption[]{};
    }

    public ReservationResult reserveCar(String optionId, String driverInfo) {
        System.out.println("Reserving car...");
        return new ReservationResult();
    }

    public boolean cancelCar(String reservationId) {
        System.out.println("Canceling car...");
        return true;
    }
}
