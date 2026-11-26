import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Veiculo> veiculos = new ArrayList<>();
    private static List<Aluguel> alugueis = new ArrayList<>();

    public static void main(String[] args) {
        inicializarDados();
        Scanner sc = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- MENU LOCADORA ---");
            System.out.println("1. Associar veiculo a um aluguel");
            System.out.println("2. Exibir todos os veiculos cadastrados");
            System.out.println("3. Exibir todos os alugueis cadastrados");
            System.out.println("4. Exibir apenas veiculos disponiveis");
            System.out.println("5. Avaliar objeto (Avaliavel)");
            System.out.println("6. Realizar inspecao em veiculo (Inspecionavel)");
            System.out.println("7. Remover veiculos em manutencao");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opcao: ");
            
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    associarVeiculo(sc);
                    break;
                case 2:
                    for (Veiculo v : veiculos) {
                        System.out.println(v);
                    }
                    break;
                case 3:
                    for (Aluguel a : alugueis) {
                        System.out.println(a);
                    }
                    break;
                case 4:
                    for (Veiculo v : veiculos) {
                        if (v.getStatus() == StatusVeiculo.DISPONIVEL) {
                            System.out.println(v);
                        }
                    }
                    break;
                case 5:
                    // TODO: nao consegui fazer o polimorfismo com instanceof pra juntar Veiculo e Aluguel numa lista so
                    System.out.println("Ainda nao terminei essa parte de avaliar...");
                    break;
                case 6:
                    // TODO: falta verificar quais veiculos implementam Inspecionavel
                    System.out.println("Falta implementar a inspecao pelo menu.");
                    break;
                case 7:
                    // TODO: tentei usar remove dentro do for e deu ConcurrentModificationException, preciso arrumar com Iterator
                    System.out.println("Erro ao remover da lista, deixei comentado pra nao travar.");
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        }
        sc.close();
    }

    public static void inicializarDados() {
        veiculos.add(new Carro("ABC-1234", "Onix", 2022, 120.0, 35000, StatusVeiculo.DISPONIVEL, 4));
        veiculos.add(new Moto("XYZ-9876", "CB 500", 2021, 90.0, 15000, StatusVeiculo.DISPONIVEL, 500));
        veiculos.add(new Van("DEF-5555", "Sprinter", 2020, 350.0, 80000, StatusVeiculo.MANUTENCAO, 15));

        alugueis.add(new AluguelBasico(1, 3));
        alugueis.add(new AluguelExecutivo(2, 5));
    }

    private static void associarVeiculo(Scanner sc) {
        System.out.print("Digite o ID do aluguel: ");
        int id = sc.nextInt();
        sc.nextLine();

        Aluguel aluguelEncontrado = null;
        for (Aluguel a : alugueis) {
            if (a.getId() == id) {
                aluguelEncontrado = a;
                break;
            }
        }

        if (aluguelEncontrado == null) {
            System.out.println("Aluguel nao encontrado.");
            return;
        }

        System.out.print("Digite a placa do veiculo: ");
        String placa = sc.nextLine();

        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                aluguelEncontrado.adicionarVeiculo(v);
                return;
            }
        }
        System.out.println("Veiculo nao encontrado.");
    }
}
