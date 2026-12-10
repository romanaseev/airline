import java.util.List;
import java.util.Scanner;

/** Консольное меню. Работает только с фасадом BookingFacade. */
public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final BookingFacade system = new BookingFacade();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nБронирование авиабилетов");
            System.out.println("1. Показать все рейсы");
            System.out.println("2. Выбрать маршрут и купить билет");
            System.out.println("3. Мои билеты");
            System.out.println("4. Вернуть билет");
            System.out.println("0. Выход");

            switch (readNumber("Ваш выбор: ", 0, 4)) {
                case 1 -> showFlights();
                case 2 -> buyTicket();
                case 3 -> showTickets();
                case 4 -> returnTicket();
                case 0 -> {
                    System.out.println("До свидания!");
                    return;
                }
            }
        }
    }

    private static void showFlights() {
        for (Flight f : system.getAllFlights()) {
            System.out.println(system.describe(f));
        }
    }

    private static void buyTicket() {
        List<String> departures = system.getDepartureCities();
        System.out.println("\nОткуда летим?");
        int choice = choose(departures);
        if (choice == 0) return;
        String from = departures.get(choice - 1);

        List<String> arrivals = system.getArrivalCities(from);
        System.out.println("\nКуда летим?");
        choice = choose(arrivals);
        if (choice == 0) return;
        String to = arrivals.get(choice - 1);

        List<Flight> flights = system.findFlights(from, to);
        System.out.println("\nДоступные рейсы:");
        choice = choose(flights.stream().map(system::describe).toList());
        if (choice == 0) return;
        Flight flight = flights.get(choice - 1);

        if (!flight.hasSeats()) {
            System.out.println("На этом рейсе нет свободных мест.");
            return;
        }

        String name = readText("ФИО пассажира: ");
        String passport = readText("Номер паспорта: ");
        Ticket ticket = system.buyTicket(flight, name, passport);
        System.out.println("Билет куплен!\n" + ticket);
    }

    private static void showTickets() {
        List<Ticket> tickets = system.getTickets();
        if (tickets.isEmpty()) {
            System.out.println("Билетов пока нет.");
        }
        tickets.forEach(System.out::println);
    }

    private static void returnTicket() {
        List<Ticket> active = system.getTickets().stream()
                .filter(t -> !t.isReturned())
                .toList();
        if (active.isEmpty()) {
            System.out.println("Нет билетов для возврата.");
            return;
        }
        System.out.println("\nКакой билет вернуть?");
        int choice = choose(active.stream().map(Ticket::toString).toList());
        if (choice == 0) return;
        int money = system.returnTicket(active.get(choice - 1).getId());
        System.out.println("Билет возвращён. Вам вернётся " + money + " руб.");
    }

    /** Печатает пронумерованный список и возвращает номер пункта (0 - назад). */
    private static int choose(List<String> items) {
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }
        System.out.println("0. Назад");
        return readNumber("Ваш выбор: ", 0, items.size());
    }

    private static int readNumber(String prompt, int min, int max) {
        while (true) {
            try {
                int n = Integer.parseInt(readText(prompt));
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException ignored) {
                // не число - спросим ещё раз
            }
            System.out.println("Введите число от " + min + " до " + max + ".");
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!in.hasNextLine()) System.exit(0);
            String line = in.nextLine().trim();
            if (!line.isEmpty()) return line;
        }
    }
}
