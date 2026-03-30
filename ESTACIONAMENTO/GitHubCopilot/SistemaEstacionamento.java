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
        return "Veículo [Placa: " + placa + "]";
    }
}

class Estacionamento {
    private int capacidade;
    private final List<Veiculo> vagas;

    public Estacionamento(int capacidade) {
        this.capacidade = capacidade;
        this.vagas = new ArrayList<>();
    }

    public boolean estacionar(Veiculo veiculo) {
        if (vagas.size() < capacidade) {
            vagas.add(veiculo);
            System.out.println("Veículo " + veiculo.getPlaca() + " estacionado com sucesso!");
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
                System.out.println("Veículo " + placa + " removido com sucesso!");
                return true;
            }
        }
        System.out.println("Veículo com placa " + placa + " não encontrado.");
        return false;
    }

    public int vagasDisponiveis() {
        return capacidade - vagas.size();
    }

    public void cadastrarCapacidade(int novaCapacidade) {
        if (novaCapacidade >= vagas.size()) {
            this.capacidade = novaCapacidade;
            System.out.println("Capacidade atualizada para " + novaCapacidade + " vagas.");
        } else {
            System.out.println("Erro: nova capacidade menor que veículos já estacionados.");
        }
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
        Scanner sc = new Scanner(System.in);
        Estacionamento estacionamento = new Estacionamento(5);

        int opcao;
        do {
            System.out.println("\n--- MENU ESTACIONAMENTO ---");
            System.out.println("1 - Estacionar veículo");
            System.out.println("2 - Remover veículo");
            System.out.println("3 - Verificar vagas disponíveis");
            System.out.println("4 - Cadastrar quantidade de vagas");
            System.out.println("5 - Listar veículos estacionados");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite a placa do veículo: ");
                    String placa = sc.nextLine();
                    estacionamento.estacionar(new Veiculo(placa));
                    break;
                case 2:
                    System.out.print("Digite a placa do veículo a remover: ");
                    String placaRemover = sc.nextLine();
                    estacionamento.remover(placaRemover);
                    break;
                case 3:
                    System.out.println("Vagas disponíveis: " + estacionamento.vagasDisponiveis());
                    break;
                case 4:
                    System.out.print("Digite a nova capacidade: ");
                    int novaCapacidade = sc.nextInt();
                    estacionamento.cadastrarCapacidade(novaCapacidade);
                    break;
                case 5:
                    estacionamento.listarVeiculos();
                    break;
                case 0:
                    System.out.println("Encerrando sistema...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        sc.close();
    }
}