public class Moto extends Veiculo implements Inspecionavel {
    private int cilindrada;

    public Moto(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem, StatusVeiculo status, int cilindrada) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    @Override
    public void realizarInspecao() {
        System.out.println("Inspecao feita na moto " + modelo + " (" + cilindrada + "cc)");
    }

    @Override
    public String toString() {
        return "[MOTO] " + super.toString() + " | Cilindrada: " + cilindrada + "cc";
    }
}
