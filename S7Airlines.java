/** S7 Airlines: без сборов, возврат 80%. */
public class S7Airlines extends Airline {
    public S7Airlines() { super("S7 Airlines"); }

    @Override
    public int calculatePrice(Flight flight) { return flight.getBasePrice(); }

    @Override
    protected int calculateRefund(int paid) { return paid * 80 / 100; }

    @Override
    protected String getCode() { return "S7"; }

    @Override
    public String getTariffInfo() { return "без сборов, возврат 80%"; }
}
