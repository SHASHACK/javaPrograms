package MovieBookingSystem;

import MovieBookingSystem.booking.Booking;
import MovieBookingSystem.seat.Seat;
import MovieBookingSystem.seat.SeatStatus;
import MovieBookingSystem.seat.SeatType;

import java.time.LocalDateTime;
import java.util.*;
/*
Requirements
The system should allow users to view the list of movies playing in different theaters.
Users should be able to select a movie, theater, and show timing to book tickets.
The system should display the seating arrangement of the selected show and allow users to choose seats.
Users should be able to make payments and confirm their booking.
The system should handle concurrent bookings and ensure seat availability is updated in real-time.
The system should support different types of seats (e.g., normal, premium) and pricing.
The system should allow theater administrators to add, update, and remove movies, shows, and seating arrangements.
The system should be scalable to handle a large number of concurrent users and bookings.
Classes, Interfaces and Enumerations
The Movie class represents a movie with properties such as ID, title, description, and duration.
The Theater class represents a theater with properties such as ID, name, location, and a list of shows.
The Show class represents a movie show in a theater, with properties such as ID, movie, theater, start time, end time, and a map of seats.
The Seat class represents a seat in a show, with properties such as ID, row, column, type, price, and status.
The SeatType enum defines the different types of seats (normal or premium).
The SeatStatus enum defines the different statuses of a seat (available or booked).
The Booking class represents a booking made by a user, with properties such as ID, user, show, selected seats, total price, and status.
The BookingStatus enum defines the different statuses of a booking (pending, confirmed, or cancelled).
The User class represents a user of the booking system, with properties such as ID, name, and email.
The MovieTicketBookingSystem class is the main class that manages the movie ticket booking system.
It follows the Singleton pattern to ensure only one instance of the system exists.
The MovieTicketBookingSystem class provides methods for adding movies, theaters,
and shows, as well as booking tickets, confirming bookings, and cancelling bookings.
Multi-threading is achieved using concurrent data structures such as ConcurrentHashMap
to handle concurrent access to shared resources like shows and bookings.
The MovieTicketBookingDemo class demonstrates the usage of the movie ticket booking system
by adding movies, theaters, shows, booking tickets, and confirming or cancelling bookings.
 */
public class MovieTicketBookingDemo {
    public static void main(String[] args) {
        MovieTicketBookingSystem bookingSystem = MovieTicketBookingSystem.getInstance();

        // Add movies
        Movie movie1 = new Movie("M1", "Movie 1", "Description 1", 120);
        Movie movie2 = new Movie("M2", "Movie 2", "Description 2", 135);
        bookingSystem.addMovie(movie1);
        bookingSystem.addMovie(movie2);

        // Add theaters
        Theater theater1 = new Theater("T1", "Theater 1", "Location 1", new ArrayList<>());
        Theater theater2 = new Theater("T2", "Theater 2", "Location 2", new ArrayList<>());
        bookingSystem.addTheater(theater1);
        bookingSystem.addTheater(theater2);

        // Add shows
        Show show1 = new Show("S1", movie1, theater1, LocalDateTime.now(), LocalDateTime.now().plusMinutes(movie1.getDurationInMinutes()), createSeats(10, 10));
        Show show2 = new Show("S2", movie2, theater2, LocalDateTime.now(), LocalDateTime.now().plusMinutes(movie2.getDurationInMinutes()), createSeats(8, 8));
        bookingSystem.addShow(show1);
        bookingSystem.addShow(show2);

        // Book tickets
        User user = new User("U1", "John Doe", "john@example.com");
        List<Seat> selectedSeats = Arrays.asList(show1.getSeats().get("1-5"), show1.getSeats().get("1-6"));
        Booking booking = bookingSystem.bookTickets(user, show1, selectedSeats);
        if (booking != null) {
            System.out.println("Booking successful. Booking ID: " + booking.getId());
            bookingSystem.confirmBooking(booking.getId());
        } else {
            System.out.println("Booking failed. Seats not available.");
        }

        // Cancel booking
        bookingSystem.cancelBooking(booking.getId());
        System.out.println("Booking canceled. Booking ID: " + booking.getId());
    }

    private static Map<String, Seat> createSeats(int rows, int columns) {
        Map<String, Seat> seats = new HashMap<>();
        for (int row = 1; row <= rows; row++) {
            for (int col = 1; col <= columns; col++) {
                String seatId = row + "-" + col;
                SeatType seatType = (row <= 2) ? SeatType.PREMIUM : SeatType.NORMAL;
                double price = (seatType == SeatType.PREMIUM) ? 150.0 : 100.0;
                Seat seat = new Seat(seatId, row, col, seatType, price, SeatStatus.AVAILABLE);
                seats.put(seatId, seat);
            }
        }
        return seats;
    }
}