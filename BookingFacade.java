import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/**
 * "Фасад": единая простая точка входа в систему.
 * Меню не знает, какие есть авиакомпании и как устроено бронирование.
 */
public class BookingFacade {
    private final List<Airline> airlines = new ArrayList<>();
    private final Map<String, Ticket> tickets = new LinkedHashMap<>();

    public BookingFacade() {
        Airline aeroflot = new Aeroflot();
        aeroflot.addFlight("SU100", "Москва", "Сочи", 7000, 50);
        aeroflot.addFlight("SU200", "Москва", "Казань", 5000, 40);
        aeroflot.addFlight("SU300", "Санкт-Петербург", "Москва", 4500, 60);

        Airline s7 = new S7Airlines();
        s7.addFlight("S7101", "Москва", "Сочи", 6800, 30);
        s7.addFlight("S7202", "Москва", "Новосибирск", 9000, 25);

        Airline pobeda = new Pobeda();
        pobeda.addFlight("DP11", "Москва", "Сочи", 6000, 1);
        pobeda.addFlight("DP22", "Санкт-Петербург", "Казань", 5500, 20);

        airlines.add(aeroflot);
        airlines.add(s7);
        airlines.add(pobeda);
    }

    public List<String> getDepartureCities() {
        TreeSet<String> cities = new TreeSet<>();
        for (Flight f : getAllFlights()) cities.add(f.getFrom());
        return new ArrayList<>(cities);
    }

    public List<String> getArrivalCities(String from) {
        TreeSet<String> cities = new TreeSet<>();
        for (Flight f : getAllFlights()) {
            if (f.getFrom().equals(from)) cities.add(f.getTo());
        }
        return new ArrayList<>(cities);
    }

    public List<Flight> findFlights(String from, String to) {
        List<Flight> result = new ArrayList<>();
        for (Flight f : getAllFlights()) {
            if (f.getFrom().equals(from) && f.getTo().equals(to)) result.add(f);
        }
        return result;
    }

    public List<Flight> getAllFlights() {
        List<Flight> result = new ArrayList<>();
        for (Airline a : airlines) result.addAll(a.getFlights());
        return result;
    }

    public String describe(Flight flight) {
        Airline a = findAirline(flight);
        return a.getName() + " | " + flight + " | цена: " + a.calculatePrice(flight)
                + " руб. (" + a.getTariffInfo() + ")";
    }

    /** Возвращает null, если мест нет. */
    public Ticket buyTicket(Flight flight, String name, String passport) {
        Ticket ticket = findAirline(flight).book(flight, new Passenger(name, passport));
        if (ticket != null) tickets.put(ticket.getId(), ticket);
        return ticket;
    }

    public List<Ticket> getTickets() {
        return new ArrayList<>(tickets.values());
    }

    /** Возвращает сумму возврата или -1, если вернуть билет нельзя. */
    public int returnTicket(String id) {
        Ticket ticket = tickets.get(id);
        if (ticket == null || ticket.isReturned()) return -1;
        return findAirline(ticket.getFlight()).refund(ticket);
    }

    private Airline findAirline(Flight flight) {
        for (Airline a : airlines) {
            if (a.owns(flight)) return a;
        }
        throw new IllegalArgumentException("Неизвестный рейс");
    }
}
