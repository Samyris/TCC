package com.estacionamento;

import java.util.HashSet;
import java.util.Set;

/**
 * Classe que gerencia a lógica do estacionamento.
 */
public class Estacionamento {

    private int capacidade;
    private Set<String> vagasOcupadas;

    /**
     * Construtor que inicializa o estacionamento.
     * Este método cumpre o Requisito 4: Cadastrar a quantidade de vagas.
     */
    public Estacionamento(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade deve ser um número positivo.");
        }
        this.capacidade = capacidade;
        this.vagasOcupadas = new HashSet<>();
    }

    /**
     * Requisito 1: Estacionar um veículo.
     *
     * @param placa A placa do veículo a ser estacionado.
     * @return true se o veículo foi estacionado, false caso contrário (lotado ou placa já existe).
     */
    public boolean estacionarVeiculo(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            System.out.println("Erro: A placa não pode ser nula ou vazia.");
            return false;
        }

        // Verifica se o estacionamento está lotado
        if (vagasOcupadas.size() >= capacidade) {
            System.out.println("Erro: Estacionamento lotado. Não é possível estacionar " + placa);
            return false;
        }

        // O método add() do Set retorna 'false' se o elemento já existir
        boolean adicionado = vagasOcupadas.add(placa.toUpperCase());

        if (adicionado) {
            System.out.println("Veículo " + placa.toUpperCase() + " estacionado com sucesso.");
            return true;
        } else {
            System.out.println("Erro: Veículo " + placa.toUpperCase() + " já está estacionado.");
            return false;
        }
    }

    /**
     * Requisito 2: Remover veículo estacionado.
     *
     * @param placa A placa do veículo a ser removido.
     * @return true se o veículo foi removido, false se ele não foi encontrado.
     */
    public boolean removerVeiculo(String placa) {
         if (placa == null || placa.trim().isEmpty()) {
            System.out.println("Erro: A placa não pode ser nula ou vazia.");
            return false;
        }

        // O método remove() do Set retorna 'false' se o elemento não existir
        boolean removido = vagasOcupadas.remove(placa.toUpperCase());

        if (removido) {
            System.out.println("Veículo " + placa.toUpperCase() + " removido com sucesso.");
            return true;
        } else {
            System.out.println("Erro: Veículo " + placa.toUpperCase() + " não encontrado no estacionamento.");
            return false;
        }
    }

    /**
     * Requisito 3: Verificar a quantidade de vagas disponíveis.
     *
     * @return O número de vagas livres.
     */
    public int verificarVagasDisponiveis() {
        return capacidade - vagasOcupadas.size();
    }

    /**
     * Método auxiliar para listar todos os veículos estacionados.
     */
    public void listarVeiculosEstacionados() {
        if (vagasOcupadas.isEmpty()) {
            System.out.println("O estacionamento está vazio.");
        } else {
            System.out.println("Veículos estacionados (" + vagasOcupadas.size() + "/" + capacidade + "):");
            for (String placa : vagasOcupadas) {
                System.out.println("- " + placa);
            }
        }
    }
}