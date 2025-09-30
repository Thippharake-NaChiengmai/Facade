package subsystem;

public class FlightBookingAPI {
    public FlightOption[] searchFlights(String criteria) {
        System.out.println("Searching flights...");
        return new FlightOption[]{};
    }

    public ReservationResult reserveFlight(String optionId, String passengerInfo) {
        System.out.println("Reserving flight...");
        return new ReservationResult();
    }

    public boolean cancelFlight(String reservationId) {
        System.out.println("Canceling flight...");
        return true;
    }
}
