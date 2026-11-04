import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArmazemService armazemService = new ArmazemService();

        while (true) {
            System.out.println("\n--- Sistema de Estoque ---");
            System.out.println("1. Criar Armazém");
            System.out.println("2. Listar Armazéns");
            System.out.println("3. Atualizar Armazém");
            System.out.println("4. Excluir Armazém");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Localização: ");
                    String loc = sc.nextLine();
                    Armazem a;
                a = armazemService.criarArmazem(nome, loc);
                    System.out.println("Criado: " + a);
                    break;
                case 2:
                    armazemService.listarArmazens().forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("ID do armazém: ");
                    int idUp = sc.nextInt(); sc.nextLine();
                    System.out.print("Novo nome: ");
                    String novoNome = sc.nextLine();
                    System.out.print("Nova localização: ");
                    String novaLoc = sc.nextLine();
                    Armazem atualizado = armazemService.atualizarArmazem(idUp, novoNome, novaLoc);
                    System.out.println("Atualizado: " + atualizado);
                    break;
                case 4:
                    System.out.print("ID do armazém: ");
                    int idDel = sc.nextInt();
                    boolean removido = armazemService.excluirArmazem(idDel);
                    System.out.println(removido ? "Excluído com sucesso!" : "Não encontrado.");
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    sc.close();
                    return;
            }
        }
    }
}
