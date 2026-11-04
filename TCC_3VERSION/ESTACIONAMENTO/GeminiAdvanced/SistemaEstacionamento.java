import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Classe que representa o veículo
class Veiculo {
    private String placa;

    public Veiculo(String placa) {
        this.placa = placa.toUpperCase();
    }

    public String getPlaca() {
        return placa;
    }
}

// Classe que gerencia a lógica do estacionamento
class Estacionamento {
    private int totalVagas;
    private List<Veiculo> veiculosEstacionados;

    public Estacionamento(int totalVagas) {
        this.totalVagas = totalVagas;
        this.veiculosEstacionados = new ArrayList<>();
    }

    // Método para estacionar
    public boolean estacionar(Veiculo veiculo) {
        if (veiculosEstacionados.size() < totalVagas) {
            // Verifica se o veículo já está no estacionamento
            for (Veiculo v : veiculosEstacionados) {
                if (v.getPlaca().equals(veiculo.getPlaca())) {
                    System.out.println("Erro: Já existe um veículo com esta placa no estacionamento.");
                    return false;
                }
            }
            veiculosEstacionados.add(veiculo);
            return true;
        } else {
            return false; // Estacionamento lotado
        }
    }

    // Método para remover o veículo
    public boolean removerVeiculo(String placa) {
        for (int i = 0; i < veiculosEstacionados.size(); i++) {
            if (veiculosEstacionados.get(i).getPlaca().equals(placa.toUpperCase())) {
                veiculosEstacionados.remove(i);
                return true;
            }
        }
        return false; // Veículo não encontrado
    }

    // Método para verificar vagas disponíveis
    public int getVagasDisponiveis() {
        return totalVagas - veiculosEstacionados.size();
    }

    public int getTotalVagas() {
        return totalVagas;
    }
}

// Classe Principal com o Menu Interativo
public class SistemaEstacionamento {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Estacionamento estacionamento = null;
        boolean executando = true;

        System.out.println("=== Bem-vindo ao Sistema de Gerenciamento de Estacionamento ===");

        // 1. Cadastrar a quantidade de vagas (Obrigatório antes de começar)
        int vagas = 0;
        while (vagas <= 0) {
            System.out.print("Para começar, digite a quantidade total de vagas do estacionamento: ");
            if (scanner.hasNextInt()) {
                vagas = scanner.nextInt();
                if (vagas <= 0) {
                    System.out.println("A quantidade de vagas deve ser maior que zero.");
                }
            } else {
                System.out.println("Por favor, digite um número válido.");
                scanner.next(); // Limpa a entrada inválida
            }
        }
        
        estacionamento = new Estacionamento(vagas);
        System.out.println("Estacionamento criado com sucesso com " + vagas + " vagas!\n");

        // Loop do Menu Principal
        while (executando) {
            System.out.println("-----------------------------------");
            System.out.println("MENU PRINCIPAL");
            System.out.println("1 - Estacionar um veículo");
            System.out.println("2 - Remover veículo estacionado");
            System.out.println("3 - Verificar vagas disponíveis");
            System.out.println("4 - Sair do sistema");
            System.out.println("-----------------------------------");
            System.out.print("Escolha uma opção: ");

            int opcao = -1;
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
            } else {
                scanner.next(); // Limpa entrada inválida
            }
            scanner.nextLine(); // Consome a quebra de linha após o número

            switch (opcao) {
                case 1: // Estacionar
                    System.out.print("Digite a placa do veículo: ");
                    String placaEntrada = scanner.nextLine();
                    if (placaEntrada.trim().isEmpty()) {
                        System.out.println("A placa não pode ser vazia.");
                        break;
                    }
                    
                    Veiculo novoVeiculo = new Veiculo(placaEntrada);
                    if (estacionamento.estacionar(novoVeiculo)) {
                        System.out.println("✅ Veículo placa " + novoVeiculo.getPlaca() + " estacionado com sucesso!");
                    } else {
                        if (estacionamento.getVagasDisponiveis() == 0) {
                            System.out.println("❌ Não foi possível estacionar. O estacionamento está LOTADO.");
                        }
                    }
                    break;

                case 2: // Remover
                    System.out.print("Digite a placa do veículo que deseja remover: ");
                    String placaSaida = scanner.nextLine();
                    if (estacionamento.removerVeiculo(placaSaida)) {
                        System.out.println("✅ Veículo placa " + placaSaida.toUpperCase() + " removido com sucesso.");
                    } else {
                        System.out.println("❌ Veículo não encontrado no estacionamento.");
                    }
                    break;

                case 3: // Verificar vagas
                    int disponiveis = estacionamento.getVagasDisponiveis();
                    int total = estacionamento.getTotalVagas();
                    System.out.println("📊 Status do Estacionamento:");
                    System.out.println("Vagas disponíveis: " + disponiveis + " de " + total);
                    break;

                case 4: // Sair
                    System.out.println("Encerrando o sistema. Até logo!");
                    executando = false;
                    break;

                default:
                    System.out.println("Opção inválida! Por favor, escolha uma opção de 1 a 4.");
                    break;
            }
        }
        
        scanner.close();
    }
}