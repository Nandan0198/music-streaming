package models;

import strategies.PaymentStrategy;
import java.util.List;

public class Booking {
    private Show show;
    private List<String> seats;
    private PaymentStrategy paymentStrategy;

    public Booking(Show show, List<String> seats, PaymentStrategy paymentStrategy) {
        this.show = show;
        this.seats = seats;
        this.paymentStrategy = paymentStrategy;
    }

    public boolean confirmBooking() {
        double totalAmount = show.getMovie().getBasePrice() * seats.size();
        return paymentStrategy.pay(totalAmount);
    }
}
