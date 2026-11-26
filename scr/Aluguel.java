import java.util.ArrayList;
import java.util.List;

public abstract class Aluguel {
    protected int id;
    protected int dias;
    protected List<Veiculo> veiculos;

    public Aluguel(int id, int dias) {
        this.id = id;
        this.dias = dias;
        this.veiculos = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public int getDias() {
        return dias;
    }

    public List<Veiculo> getVeiculos() {
        return veiculos;
    }

    public void adicionarVeiculo(Veiculo v) {
        if (v.getStatus() == StatusVeiculo.DISPONIVEL) {
            veiculos.add(v);
            v.setStatus(StatusVeiculo.ALUGADO);
            System.out.println("Veiculo " + v.getPlaca() + " adicionado ao aluguel " + id);
        } else {
            System.out.println("Veiculo indisponivel!");
        }
    }

    @Override
    public String toString() {
        return "Aluguel ID: " + id + " | Dias: " + dias + " | Qtd veiculos: " + veiculos.size();
    }
}
