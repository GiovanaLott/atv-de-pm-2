public class AluguelBasico extends Aluguel {
    private int limiteKmDia = 100;
    private boolean seguroIncluso = false;

    public AluguelBasico(int id, int dias) {
        super(id, dias);
    }

    @Override
    public String toString() {
        return "[BASICO] " + super.toString() + " | Limite KM/dia: " + limiteKmDia + " | Seguro: Nao";
    }
}
