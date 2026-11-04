package com.estacionamento;

import java.util.Scanner;

public class SistemaEstacionamento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Requisito 4: Cadastrar a quantidade de vagas (na inicialização do sistema)
        System.out.println("--- Bem-vindo ao Sistema de Estacionamento ---");
        System.out.print("Por favor, digite a capacidade total do estacionamento: ");
        int capacidade = scanner.nextInt();
        scanner.nextLine(); // Consome a quebra de linha (importante!)

        Estacionamento estacionamento = new Estacionamento(capacidade);
        System.out.println("Estacionamento configurado com " + capacidade + " vagas.");

        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            
            // Tratamento para garantir que o usuário digite um número
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Consome a quebra de linha

                switch (opcao) {
                    case 1:
                        // Estacionar
                        System.out.print("Digite a placa do veículo para estacionar: ");
                        String placaEstacionar = scanner.nextLine();
                        estacionamento.estacionarVeiculo(placaEstacionar);
                        break;
                    case 2:
                        // Remover
                        System.out.print("Digite a placa do veículo para remover: ");
                        String placaRemover = scanner.nextLine();
                        estacionamento.removerVeiculo(placaRemover);
                        break;
                    case 3:
                        // Verificar vagas
                        int vagas = estacionamento.verificarVagasDisponiveis();
                        System.out.println("Vagas disponíveis no momento: " + vagas);
                        break;
                    case 4:
                        // Listar veículos (bônus)
                        estacionamento.listarVeiculosEstacionados();
                        break;
                    case 0:
                        System.out.println("Obrigado por usar o sistema. Encerrando...");
                        break;
                    default:
                        System.out.println("Opção inválida. Por favor, tente novamente.");
                }
            } else {
                System.out.println("Erro: Entrada inválida. Por favor, digite um número.");
                scanner.nextLine(); // Limpa o buffer do scanner
            }
            
            System.out.println("----------------------------------------");
        }

        scanner.close();
    }

    /**
     * Exibe o menu de opções para o usuário.
     */
    public static void exibirMenu() {
        System.out.println("\nEscolha uma opção:");
        System.out.println("1. Estacionar veículo");
        System.out.println("2. Remover veículo");
        System.out.println("3. Verificar vagas disponíveis");
        System.out.println("4. Listar veículos estacionados");
        System.out.println("0. Sair");
        System.out.print("Opção: ");
    }
}