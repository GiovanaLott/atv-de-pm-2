import java.util.ArrayList;
import java.util.List;

public class Van extends Veiculo implements Avaliavel, Inspecionavel {
    private int maxPassageiros;
    private List<Integer> avaliacoes;

    public Van(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem, StatusVeiculo status, int maxPassageiros) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.maxPassageiros = maxPassageiros;
        this.avaliacoes = new ArrayList<>();
    }

    public int getMaxPassageiros() {
        return maxPassageiros;
    }

    @Override
    public void avaliar(int nota) {
        avaliacoes.add(nota);
        System.out.println("Nota " + nota + " adicionada para a Van " + modelo);
    }

    @Override
    public void realizarInspecao() {
        System.out.println("Inspecao concluida na Van " + modelo);
    }

    @Override
    public String toString() {
        return "[VAN] " + super.toString() + " | Max Passageiros: " + maxPassageiros;
    }
}
