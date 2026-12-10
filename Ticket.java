/** Купленный билет. */
public class Ticket {
    private final String id;
    private final Passenger passenger;
    private final Flight flight;
    private final int price;
    private boolean returned;

    public Ticket(String id, Passenger passenger, Flight flight, int price) {
        this.id = id;
        this.passenger = passenger;
        this.flight = flight;
        this.price = price;
    }

    public String getId() { return id; }
    public Flight getFlight() { return flight; }
    public int getPrice() { return price; }
    public boolean isReturned() { return returned; }
    public void markReturned() { returned = true; }

    public String toString() {
        return "Билет " + id + " | " + passenger + " | " + flight.getNumber() + " "
                + flight.getFrom() + " -> " + flight.getTo() + " | " + price + " руб. | "
                + (returned ? "возвращен" : "активен");
    }
}
