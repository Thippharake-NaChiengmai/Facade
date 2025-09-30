package subsystem;

public class HotelBookingAPI {
    public HotelOption[] searchHotels(String criteria) {
        System.out.println("Searching hotels...");
        return new HotelOption[]{};
    }

    public ReservationResult reserveRoom(String optionId, String guestInfo) {
        System.out.println("Reserving hotel...");
        return new ReservationResult();
    }

    public boolean cancelRoom(String reservationId) {
        System.out.println("Canceling hotel...");
        return true;
    }
}

