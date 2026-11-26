public class AluguelPremium extends Aluguel {
    private boolean seguroIncluso = true;

    public AluguelPremium(int id, int dias) {
        super(id, dias);
    }

    @Override
    public String toString() {
        return "[PREMIUM] " + super.toString() + " | KM: Ilimitada | Seguro: Sim";
    }
}
