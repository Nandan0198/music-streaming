package models;

import observers.ShowObserver;
import java.util.ArrayList;
import java.util.List;

public class Show {
    private String showId;
    private Movie movie;
    private String time;
    private List<Seat> seats = new ArrayList<>();
    private List<ShowObserver> observers = new ArrayList<>();

    public Show(String showId, Movie movie, String time) {
        this.showId = showId;
        this.movie = movie;
        this.time = time;

        // create seats
        for (int i = 1; i <= 10; i++) {
            seats.add(new Seat("B" + i));
        }
    }

    public void addObserver(ShowObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(String message) {
        for (ShowObserver observer : observers) {
            observer.update(message);
        }
    }

    public void bookSeat(String seatId) {
        for (Seat seat : seats) {
            if (seat.getSeatId().equals(seatId) && seat.bookSeat()) {
                notifyObservers("Seat " + seatId + " booked for show " + showId);
                return;
            }
        }
        System.out.println("Seat " + seatId + " not available");
    }

    public Movie getMovie() {
        return movie;
    }

    public String getTime() {
        return time;
    }
}
