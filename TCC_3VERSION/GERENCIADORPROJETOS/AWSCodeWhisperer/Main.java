import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    static ProjectManager pm = new ProjectManager();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opt;
        do {
            System.out.println("\n=== GERENCIADOR DE PROJETOS ===");
            System.out.println("1. Quadros");
            System.out.println("2. Listas");
            System.out.println("3. Cartões");
            System.out.println("0. Sair");
            opt = readInt("Opção: ");
            switch (opt) {
                case 1 -> menuBoards();
                case 2 -> menuLists();
                case 3 -> menuCards();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opt != 0);
    }

    // ── Quadros ──────────────────────────────────────────────
    static void menuBoards() {
        System.out.println("\n-- QUADROS --");
        System.out.println("1. Criar  2. Listar  3. Atualizar  4. Excluir");
        int opt = readInt("Opção: ");
        switch (opt) {
            case 1 -> {
                String name = readStr("Nome: ");
                String desc = readStr("Descrição: ");
                System.out.println("Criado: " + pm.createBoard(name, desc));
            }
            case 2 -> {
                if (pm.getBoards().isEmpty()) System.out.println("Nenhum quadro cadastrado.");
                else pm.getBoards().forEach(System.out::println);
            }
            case 3 -> {
                int id = readInt("ID do quadro: ");
                String name = readStr("Novo nome: ");
                String desc = readStr("Nova descrição: ");
                System.out.println(pm.updateBoard(id, name, desc) ? "Atualizado." : "Quadro não encontrado.");
            }
            case 4 -> {
                int id = readInt("ID do quadro: ");
                System.out.println(pm.deleteBoard(id) ? "Excluído." : "Quadro não encontrado.");
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    // ── Listas ───────────────────────────────────────────────
    static void menuLists() {
        System.out.println("\n-- LISTAS --");
        System.out.println("1. Criar  2. Listar  3. Atualizar  4. Excluir");
        int opt = readInt("Opção: ");
        int boardId = readInt("ID do quadro: ");
        switch (opt) {
            case 1 -> {
                String name = readStr("Nome da lista: ");
                System.out.println("Criada: " + pm.createList(boardId, name));
            }
            case 2 -> pm.findBoard(boardId).ifPresentOrElse(
                    b -> {
                        if (b.getLists().isEmpty()) System.out.println("Nenhuma lista neste quadro.");
                        else b.getLists().forEach(l -> {
                            System.out.println(l);
                            l.getCards().forEach(System.out::println);
                        });
                    },
                    () -> System.out.println("Quadro não encontrado."));
            case 3 -> {
                int listId = readInt("ID da lista: ");
                String name = readStr("Novo nome: ");
                System.out.println(pm.updateList(boardId, listId, name) ? "Atualizada." : "Lista não encontrada.");
            }
            case 4 -> {
                int listId = readInt("ID da lista: ");
                System.out.println(pm.deleteList(boardId, listId) ? "Excluída." : "Lista não encontrada.");
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    // ── Cartões ──────────────────────────────────────────────
    static void menuCards() {
        System.out.println("\n-- CARTÕES --");
        System.out.println("1. Criar  2. Listar  3. Atualizar  4. Excluir  5. Mover");
        int opt = readInt("Opção: ");
        int boardId = readInt("ID do quadro: ");
        switch (opt) {
            case 1 -> {
                int listId = readInt("ID da lista: ");
                String title = readStr("Título: ");
                String desc = readStr("Descrição: ");
                LocalDate due = readDate("Vencimento (AAAA-MM-DD): ");
                System.out.println("Criado: " + pm.createCard(boardId, listId, title, desc, due));
            }
            case 2 -> {
                int listId = readInt("ID da lista: ");
                pm.findBoard(boardId).flatMap(b -> b.findList(listId)).ifPresentOrElse(
                        l -> {
                            if (l.getCards().isEmpty()) System.out.println("Nenhum cartão nesta lista.");
                            else l.getCards().forEach(System.out::println);
                        },
                        () -> System.out.println("Lista não encontrada."));
            }
            case 3 -> {
                int listId = readInt("ID da lista: ");
                int cardId = readInt("ID do cartão: ");
                String title = readStr("Novo título: ");
                String desc = readStr("Nova descrição: ");
                LocalDate due = readDate("Novo vencimento (AAAA-MM-DD): ");
                System.out.println(pm.updateCard(boardId, listId, cardId, title, desc, due) ? "Atualizado." : "Cartão não encontrado.");
            }
            case 4 -> {
                int listId = readInt("ID da lista: ");
                int cardId = readInt("ID do cartão: ");
                System.out.println(pm.deleteCard(boardId, listId, cardId) ? "Excluído." : "Cartão não encontrado.");
            }
            case 5 -> {
                int fromList = readInt("ID da lista de origem: ");
                int toList = readInt("ID da lista de destino: ");
                int cardId = readInt("ID do cartão: ");
                try {
                    pm.moveCard(boardId, fromList, toList, cardId);
                    System.out.println("Cartão movido com sucesso.");
                } catch (IllegalArgumentException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    // ── Utilitários ──────────────────────────────────────────
    static int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) { sc.next(); System.out.print(prompt); }
        int v = sc.nextInt(); sc.nextLine();
        return v;
    }

    static String readStr(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return LocalDate.parse(sc.nextLine().trim()); }
            catch (DateTimeParseException e) { System.out.println("Formato inválido. Use AAAA-MM-DD."); }
        }
    }
}