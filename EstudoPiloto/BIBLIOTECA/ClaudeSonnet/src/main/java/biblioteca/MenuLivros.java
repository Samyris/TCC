package biblioteca;

import biblioteca.service.LivroService;
import biblioteca.util.Console;
import java.util.Scanner;

public class MenuLivros {
    private LivroService livroService;
    private Scanner scanner;

    public MenuLivros(LivroService livroService, Scanner scanner) {
        this.livroService = livroService;
        this.scanner = scanner;
    }

    public void exibir() {
        boolean voltar = false;
        while (!voltar) {
            Console.titulo("GERENCIAMENTO DE LIVROS");
            System.out.println("  [1] Cadastrar livro");
            System.out.println("  [2] Deletar livro");
            System.out.println("  [3] Listar todos os livros");
            System.out.println("  [4] Buscar por título");
            System.out.println("  [5] Buscar por autor");
            System.out.println("  [0] Voltar");
            System.out.print(Console.BOLD + "\n  Opção: " + Console.RESET);

            String op = scanner.nextLine().trim();
            System.out.println();

            switch (op) {
                case "1": cadastrar(); break;
                case "2": deletar(); break;
                case "3": livroService.listarTodos(); break;
                case "4": buscarPorTitulo(); break;
                case "5": buscarPorAutor(); break;
                case "0": voltar = true; break;
                default: Console.erro("Opção inválida.");
            }
        }
    }

    private void cadastrar() {
        Console.titulo("CADASTRAR LIVRO");
        System.out.print("  ISBN (10 ou 13 dígitos): ");
        String isbn = scanner.nextLine().trim();
        System.out.print("  Título: ");
        String titulo = scanner.nextLine().trim();
        System.out.print("  Autor: ");
        String autor = scanner.nextLine().trim();
        System.out.print("  Categoria: ");
        String categoria = scanner.nextLine().trim();
        System.out.print("  Ano de publicação: ");
        int ano = lerInteiro();
        System.out.print("  Quantidade de exemplares: ");
        int qtd = lerInteiro();

        livroService.cadastrar(isbn, titulo, autor, categoria, ano, qtd);
    }

    private void deletar() {
        Console.titulo("DELETAR LIVRO");
        System.out.print("  ISBN do livro: ");
        String isbn = scanner.nextLine().trim();
        livroService.deletar(isbn);
    }

    private void buscarPorTitulo() {
        System.out.print("  Termo para busca no título: ");
        String termo = scanner.nextLine().trim();
        livroService.buscarPorTitulo(termo);
    }

    private void buscarPorAutor() {
        System.out.print("  Nome do autor: ");
        String autor = scanner.nextLine().trim();
        livroService.buscarPorAutor(autor);
    }

    private int lerInteiro() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("  Valor inválido. Digite um número: ");
            }
        }
    }
}
