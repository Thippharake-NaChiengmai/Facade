package facade;

import domain.*;
import subsystem.*;

public class TravelFacade {
    private FlightBookingAPI flightService = new FlightBookingAPI();
    private HotelBookingAPI hotelService = new HotelBookingAPI();
    private CarRentalService carService = new CarRentalService();
    private PaymentService paymentService = new PaymentService();

    public BookingResponse bookTravelPackage(BookingRequest request) {
        System.out.println("\n=== Travel Package Booking Process ===");

        // Reserve Flight
        ReservationResult flight = flightService.reserveFlight(request.flightOptionId, request.userId);
        flight.success = true;
        flight.reservationId = "FL-" + System.currentTimeMillis();
        System.out.println("✈️ Flight Reservation: " + (flight.success ? "SUCCESS" : "FAILED") + " (ID: " + flight.reservationId + ")");
        // Reserve Hotel
        ReservationResult hotel = hotelService.reserveRoom(request.hotelOptionId, request.userId);
        hotel.success = false;
        hotel.message = "No rooms available for the specified dates";
        System.out.println("🏨 Hotel Reservation: " + (hotel.success ? "SUCCESS" : "FAILED") + " (" + hotel.message + ")");
        // Reserve Car
        ReservationResult car = carService.reserveCar(request.carOptionId, request.userId);
        car.success = true;
        car.reservationId = "CAR-" + System.currentTimeMillis();
        System.out.println("🚗 Car Rental: " + (car.success ? "SUCCESS" : "FAILED") + " (ID: " + car.reservationId + ")");

        // Payment
        PaymentInfo paymentInfo = new PaymentInfo();
        PaymentResult payResult = paymentService.authorize(paymentInfo, 1000);
        System.out.println("💳 Payment Authorization: " + (payResult.success ? "SUCCESS" : "FAILED"));

        BookingResponse response = new BookingResponse();
        response.success = payResult.success;
        response.bookingId = "BK001";
        response.message = response.success ? "Booking successful!" : "Booking failed!";
        return response;
    }

    public BookingStatus getBookingStatus(String bookingId) {
        BookingStatus status = new BookingStatus();
        status.bookingId = bookingId;
        status.status = "Confirmed";
        status.details = "All reservations completed.";
        return status;
    }
}

