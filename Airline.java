import java.util.ArrayList;
import java.util.List;

/**
 * Базовый класс авиакомпании.
 * Метод book() - это "Шаблонный метод": порядок шагов бронирования общий,
 * а отдельные шаги переопределяются в наследниках.
 */
public abstract class Airline {
    private final String name;
    private final List<Flight> flights = new ArrayList<>();
    private int ticketCounter;

    protected Airline(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public List<Flight> getFlights() { return List.copyOf(flights); }
    public boolean owns(Flight flight) { return flights.contains(flight); }

    public void addFlight(String number, String from, String to, int basePrice, int seats) {
        flights.add(new Flight(number, from, to, basePrice, seats));
    }

    /** Шаблонный метод. final - наследники не могут изменить порядок шагов. */
    public final Ticket book(Flight flight, Passenger passenger) {
        if (!flight.hasSeats()) {                 // 1. проверка мест
            return null;
        }
        flight.takeSeat();                        // 2. резервирование места
        int price = calculatePrice(flight);       // 3. расчёт цены
        ticketCounter++;                          // 4. оформление билета
        String id = getCode() + "-" + ticketCounter;
        return new Ticket(id, passenger, flight, price);
    }

    /** Возврат билета. Возвращает сумму, которую получит пассажир. */
    public int refund(Ticket ticket) {
        ticket.markReturned();
        ticket.getFlight().releaseSeat();
        return calculateRefund(ticket.getPrice());
    }

    // Шаги, которые у каждой авиакомпании свои
    public abstract int calculatePrice(Flight flight);
    protected abstract int calculateRefund(int paid);
    protected abstract String getCode();
    public abstract String getTariffInfo();
}
