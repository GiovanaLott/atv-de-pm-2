public class AluguelExecutivo extends Aluguel implements Avaliavel {
    private boolean motoristaParticular = true;
    private int notaMotorista;

    public AluguelExecutivo(int id, int dias) {
        super(id, dias);
    }

    @Override
    public void avaliar(int nota) {
        this.notaMotorista = nota;
        System.out.println("Aluguel Executivo " + id + " avaliado com nota " + nota);
    }

    @Override
    public String toString() {
        return "[EXECUTIVO] " + super.toString() + " | KM: Ilimitada | Motorista Particular: Sim";
    }
}
