/** Аэрофлот: сервисный сбор, возврат 90%. */
public class Aeroflot extends Airline {
    public Aeroflot() { super("Аэрофлот"); }

    @Override
    public int calculatePrice(Flight flight) { return flight.getBasePrice() + 500; }

    @Override
    protected int calculateRefund(int paid) { return paid * 90 / 100; }

    @Override
    protected String getCode() { return "SU"; }

    @Override
    public String getTariffInfo() { return "сбор 500 руб., возврат 90%"; }
}
