/** Рейс авиакомпании. */
public class Flight {
    private final String number;
    private final String from;
    private final String to;
    private final int basePrice;
    private int freeSeats;

    public Flight(String number, String from, String to, int basePrice, int freeSeats) {
        this.number = number;
        this.from = from;
        this.to = to;
        this.basePrice = basePrice;
        this.freeSeats = freeSeats;
    }

    public String getNumber() { return number; }
    public String getFrom() { return from; }
    public String getTo() { return to; }
    public int getBasePrice() { return basePrice; }
    public int getFreeSeats() { return freeSeats; }

    public boolean hasSeats() { return freeSeats > 0; }
    public void takeSeat() { freeSeats--; }
    public void releaseSeat() { freeSeats++; }

    public String toString() {
        return number + ": " + from + " -> " + to + ", свободных мест: " + freeSeats;
    }
}
