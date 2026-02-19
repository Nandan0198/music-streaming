package models;

public class Seat {
    private String seatId;
    private boolean available = true;

    public Seat(String seatId) {
        this.seatId = seatId;
    }

    public String getSeatId() {
        return seatId;
    }

    public boolean bookSeat() {
        if (available) {
            available = false;
            return true;
        }
        return false;
    }
}
