import java.util.ArrayList;
import java.util.List;

public class Carro extends Veiculo implements Avaliavel {
    private int qtdPortas;
    private List<Integer> avaliacoes;

    public Carro(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem, StatusVeiculo status, int qtdPortas) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.qtdPortas = qtdPortas;
        this.avaliacoes = new ArrayList<>();
    }

    public int getQtdPortas() {
        return qtdPortas;
    }

    @Override
    public void avaliar(int nota) {
        avaliacoes.add(nota);
        System.out.println("Nota " + nota + " registrada para o carro " + modelo);
    }

    @Override
    public String toString() {
        return "[CARRO] " + super.toString() + " | Portas: " + qtdPortas;
    }
}
