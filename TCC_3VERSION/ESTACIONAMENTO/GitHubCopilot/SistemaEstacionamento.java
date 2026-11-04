import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Veiculo {
    private String placa;

    public Veiculo(String placa) {
        this.placa = placa;
    }

    public String getPlaca() {
        return placa;
    }

    @Override
    public String toString() {
        return "Veículo [placa=" + placa + "]";
    }
}

class Estacionamento {
    private int capacidade;
    private List<Veiculo> vagas;

    public Estacionamento(int capacidade) {
        this.capacidade = capacidade;
        this.vagas = new ArrayList<>();
    }

    public boolean estacionar(Veiculo veiculo) {
        if (vagas.size() < capacidade) {
            vagas.add(veiculo);
            System.out.println("Veículo " + veiculo.getPlaca() + " estacionado com sucesso.");
            return true;
        } else {
            System.out.println("Estacionamento cheio. Não há vagas disponíveis.");
            return false;
        }
    }

    public boolean remover(String placa) {
        for (Veiculo v : vagas) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                vagas.remove(v);
                System.out.println("Veículo " + placa + " removido com sucesso.");
                return true;
            }
        }
        System.out.println("Veículo com placa " + placa + " não encontrado.");
        return false;
    }

    public int vagasDisponiveis() {
        return capacidade - vagas.size();
    }

    public void listarVeiculos() {
        if (vagas.isEmpty()) {
            System.out.println("Nenhum veículo estacionado.");
        } else {
            System.out.println("Veículos estacionados:");
            for (Veiculo v : vagas) {
                System.out.println(v);
            }
        }
    }
}

public class SistemaEstacionamento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Informe a quantidade de vagas do estacionamento: ");
        int capacidade = scanner.nextInt();
        Estacionamento estacionamento = new Estacionamento(capacidade);

        int opcao;
        do {
            System.out.println("\n--- Menu Estacionamento ---");
            System.out.println("1 - Estacionar veículo");
            System.out.println("2 - Remover veículo");
            System.out.println("3 - Verificar vagas disponíveis");
            System.out.println("4 - Listar veículos estacionados");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // consumir quebra de linha

            switch (opcao) {
                case 1:
                    System.out.print("Digite a placa do veículo: ");
                    String placa = scanner.nextLine();
                    estacionamento.estacionar(new Veiculo(placa));
                    break;
                case 2:
                    System.out.print("Digite a placa do veículo a remover: ");
                    String placaRemover = scanner.nextLine();
                    estacionamento.remover(placaRemover);
                    break;
                case 3:
                    System.out.println("Vagas disponíveis: " + estacionamento.vagasDisponiveis());
                    break;
                case 4:
                    estacionamento.listarVeiculos();
                    break;
                case 0:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
