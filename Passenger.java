/** Пассажир. */
public class Passenger {
    private final String name;
    private final String passport;

    public Passenger(String name, String passport) {
        this.name = name;
        this.passport = passport;
    }

    public String toString() {
        return name + " (паспорт " + passport + ")";
    }
}
