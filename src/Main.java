import factories.IMAXMovieFactory;
import factories.MovieFactory;
import models.Booking;
import models.Movie;
import models.Show;
import observers.TheaterManager;
import observers.User;
import strategies.CreditCardPayment;
import strategies.PaymentStrategy;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== MOVIE TICKET BOOKING SYSTEM ===");

        // Factory Method
        MovieFactory factory = new IMAXMovieFactory();
        Movie movie = factory.createMovie("Dune: Part Two", 166);

        // Create show
        Show show = new Show("S002", movie, "20:30");

        // Observer Pattern
        User user = new User("Bob Smith", "bob@email.com");
        TheaterManager manager = new TheaterManager();
        show.addObserver(user);
        show.addObserver(manager);

        // Book seats
        show.bookSeat("B3");
        show.bookSeat("B4");

        // Strategy Pattern (Payment)
        PaymentStrategy payment = new CreditCardPayment("1234567890123456");
        Booking booking = new Booking(show, Arrays.asList("B3", "B4"), payment);

        if (booking.confirmBooking()) {
            System.out.println("Booking confirmed! Enjoy your movie!");
        }
    }
}
