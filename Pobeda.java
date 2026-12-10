/** Победа (лоукостер): скидка 20%, возврат только 50%. */
public class Pobeda extends Airline {
    public Pobeda() { super("Победа"); }

    @Override
    public int calculatePrice(Flight flight) { return flight.getBasePrice() * 80 / 100; }

    @Override
    protected int calculateRefund(int paid) { return paid * 50 / 100; }

    @Override
    protected String getCode() { return "DP"; }

    @Override
    public String getTariffInfo() { return "скидка 20%, возврат 50%"; }
}
