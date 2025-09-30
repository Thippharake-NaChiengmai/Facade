import domain.*;
import facade.TravelFacade;

public class FacadePatternExample {
    public static void main(String[] args) {
        TravelFacade facade = new TravelFacade();

        BookingRequest request = new BookingRequest();
        request.userId = "user123";
        request.flightOptionId = "FL123";
        request.hotelOptionId = "HT456";
        request.carOptionId = "CR789";

        BookingResponse response = facade.bookTravelPackage(request);
        System.out.println("\n=== Booking Summary ===");
        System.out.println("Final Result: " + response.message);
        
        BookingStatus status = facade.getBookingStatus(response.bookingId);
        System.out.println("Booking ID: " + status.bookingId);
        System.out.println("Status: " + status.status);
        System.out.println("Details: " + status.details);
    }
}
