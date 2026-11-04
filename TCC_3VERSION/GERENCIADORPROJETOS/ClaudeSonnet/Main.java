import java.util.List;
import java.util.Scanner;

public class Main {

    static BoardManager manager = new BoardManager();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        banner();
        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = prompt("Escolha");
            switch (choice) {
                case "1" -> menuBoards();
                case "0" -> { System.out.println("\n  Até logo! 👋\n"); running = false; }
                default  -> warn("Opção inválida.");
            }
        }
    }

    // ─── MENUS DE QUADROS ─────────────────────────────────────────────────────

    static void menuBoards() {
        boolean back = false;
        while (!back) {
            header("QUADROS");
            System.out.println("  [1] Criar quadro");
            System.out.println("  [2] Listar quadros");
            System.out.println("  [3] Ver quadro (listas e cartões)");
            System.out.println("  [4] Atualizar quadro");
            System.out.println("  [5] Excluir quadro");
            System.out.println("  [6] Gerenciar listas de um quadro");
            System.out.println("  [0] Voltar");
            String c = prompt("Escolha");
            switch (c) {
                case "1" -> createBoard();
                case "2" -> listBoards();
                case "3" -> viewBoard();
                case "4" -> updateBoard();
                case "5" -> deleteBoard();
                case "6" -> selectBoardForLists();
                case "0" -> back = true;
                default  -> warn("Opção inválida.");
            }
        }
    }

    static void createBoard() {
        header("CRIAR QUADRO");
        String name = prompt("Nome do quadro");
        String desc = prompt("Descrição");
        Board b = manager.createBoard(name, desc);
        ok("Quadro \"" + b.getName() + "\" criado com ID " + b.getId() + "!");
    }

    static void listBoards() {
        header("QUADROS");
        List<Board> boards = manager.getBoards();
        if (boards.isEmpty()) { info("Nenhum quadro cadastrado."); return; }
        boards.forEach(Board::display);
    }

    static void viewBoard() {
        header("VER QUADRO");
        listBoards();
        int id = promptInt("ID do quadro");
        Board b = manager.findBoard(id);
        if (b == null) { warn("Quadro não encontrado."); return; }
        System.out.println("\n  Quadro: " + b.getName() + " — " + b.getDescription());
        if (b.getLists().isEmpty()) { info("Nenhuma lista neste quadro."); return; }
        b.getLists().forEach(TaskList::displayWithCards);
    }

    static void updateBoard() {
        header("ATUALIZAR QUADRO");
        listBoards();
        int id = promptInt("ID do quadro");
        Board b = manager.findBoard(id);
        if (b == null) { warn("Quadro não encontrado."); return; }
        System.out.println("  (deixe em branco para manter o valor atual)");
        String name = prompt("Novo nome [" + b.getName() + "]");
        String desc = prompt("Nova descrição [" + b.getDescription() + "]");
        manager.updateBoard(id,
            name.isBlank() ? null : name,
            desc.isBlank() ? null : desc);
        ok("Quadro atualizado!");
    }

    static void deleteBoard() {
        header("EXCLUIR QUADRO");
        listBoards();
        int id = promptInt("ID do quadro a excluir");
        Board b = manager.findBoard(id);
        if (b == null) { warn("Quadro não encontrado."); return; }
        String confirm = prompt("Confirmar exclusão de \"" + b.getName() + "\"? (s/n)");
        if (!confirm.equalsIgnoreCase("s")) { info("Cancelado."); return; }
        manager.deleteBoard(id);
        ok("Quadro excluído!");
    }

    // ─── MENUS DE LISTAS ──────────────────────────────────────────────────────

    static void selectBoardForLists() {
        header("SELECIONAR QUADRO");
        listBoards();
        int id = promptInt("ID do quadro");
        Board b = manager.findBoard(id);
        if (b == null) { warn("Quadro não encontrado."); return; }
        menuLists(b);
    }

    static void menuLists(Board board) {
        boolean back = false;
        while (!back) {
            header("LISTAS — Quadro: " + board.getName());
            System.out.println("  [1] Criar lista");
            System.out.println("  [2] Listar listas");
            System.out.println("  [3] Atualizar lista");
            System.out.println("  [4] Excluir lista");
            System.out.println("  [5] Gerenciar cartões de uma lista");
            System.out.println("  [6] Mover cartão entre listas");
            System.out.println("  [0] Voltar");
            String c = prompt("Escolha");
            switch (c) {
                case "1" -> createList(board);
                case "2" -> listLists(board);
                case "3" -> updateList(board);
                case "4" -> deleteList(board);
                case "5" -> selectListForCards(board);
                case "6" -> moveCard(board);
                case "0" -> back = true;
                default  -> warn("Opção inválida.");
            }
        }
    }

    static void createList(Board board) {
        header("CRIAR LISTA");
        String name = prompt("Nome da lista");
        TaskList list = manager.createList(board.getId(), name);
        ok("Lista \"" + list.getName() + "\" criada com ID " + list.getId() + "!");
    }

    static void listLists(Board board) {
        header("LISTAS");
        List<TaskList> lists = manager.getLists(board.getId());
        if (lists == null || lists.isEmpty()) { info("Nenhuma lista neste quadro."); return; }
        lists.forEach(TaskList::display);
    }

    static void updateList(Board board) {
        header("ATUALIZAR LISTA");
        listLists(board);
        int id = promptInt("ID da lista");
        TaskList list = board.findListById(id);
        if (list == null) { warn("Lista não encontrada."); return; }
        String name = prompt("Novo nome [" + list.getName() + "]");
        manager.updateList(board.getId(), id, name.isBlank() ? null : name);
        ok("Lista atualizada!");
    }

    static void deleteList(Board board) {
        header("EXCLUIR LISTA");
        listLists(board);
        int id = promptInt("ID da lista a excluir");
        TaskList list = board.findListById(id);
        if (list == null) { warn("Lista não encontrada."); return; }
        String confirm = prompt("Confirmar exclusão de \"" + list.getName() + "\"? (s/n)");
        if (!confirm.equalsIgnoreCase("s")) { info("Cancelado."); return; }
        manager.deleteList(board.getId(), id);
        ok("Lista excluída!");
    }

    // ─── MOVER CARTÃO ─────────────────────────────────────────────────────────

    static void moveCard(Board board) {
        header("MOVER CARTÃO");
        System.out.println("  Listas disponíveis:");
        listLists(board);
        int fromId = promptInt("ID da lista de ORIGEM");
        TaskList from = board.findListById(fromId);
        if (from == null) { warn("Lista de origem não encontrada."); return; }
        System.out.println("\n  Cartões na lista \"" + from.getName() + "\":");
        from.displayWithCards();
        int cardId = promptInt("ID do cartão a mover");
        int toId   = promptInt("ID da lista de DESTINO");
        String result = manager.moveCard(board.getId(), fromId, cardId, toId);
        if ("ok".equals(result)) ok("Cartão movido com sucesso!");
        else warn(result);
    }

    // ─── MENUS DE CARTÕES ─────────────────────────────────────────────────────

    static void selectListForCards(Board board) {
        header("SELECIONAR LISTA");
        listLists(board);
        int id = promptInt("ID da lista");
        TaskList list = board.findListById(id);
        if (list == null) { warn("Lista não encontrada."); return; }
        menuCards(board, list);
    }

    static void menuCards(Board board, TaskList list) {
        boolean back = false;
        while (!back) {
            header("CARTÕES — Lista: " + list.getName());
            System.out.println("  [1] Criar cartão");
            System.out.println("  [2] Listar cartões");
            System.out.println("  [3] Ver cartão detalhado");
            System.out.println("  [4] Atualizar cartão");
            System.out.println("  [5] Excluir cartão");
            System.out.println("  [0] Voltar");
            String c = prompt("Escolha");
            switch (c) {
                case "1" -> createCard(board, list);
                case "2" -> listCards(board, list);
                case "3" -> viewCard(list);
                case "4" -> updateCard(board, list);
                case "5" -> deleteCard(board, list);
                case "0" -> back = true;
                default  -> warn("Opção inválida.");
            }
        }
    }

    static void createCard(Board board, TaskList list) {
        header("CRIAR CARTÃO");
        String title = prompt("Título do cartão");
        String desc  = prompt("Descrição");
        String due   = prompt("Data de vencimento (dd/MM/yyyy) [Enter para pular]");
        Card card = manager.createCard(board.getId(), list.getId(), title, desc, due);
        if (card == null) { warn("Erro ao criar cartão."); return; }
        ok("Cartão \"" + card.getTitle() + "\" criado com ID " + card.getId() + "!");
    }

    static void listCards(Board board, TaskList list) {
        header("CARTÕES");
        list.displayWithCards();
    }

    static void viewCard(TaskList list) {
        header("VER CARTÃO");
        list.displayWithCards();
        int id = promptInt("ID do cartão");
        Card card = list.findCardById(id);
        if (card == null) { warn("Cartão não encontrado."); return; }
        card.displayFull();
    }

    static void updateCard(Board board, TaskList list) {
        header("ATUALIZAR CARTÃO");
        list.displayWithCards();
        int id = promptInt("ID do cartão");
        Card card = list.findCardById(id);
        if (card == null) { warn("Cartão não encontrado."); return; }
        System.out.println("  (deixe em branco para manter o valor atual)");
        String title = prompt("Novo título [" + card.getTitle() + "]");
        String desc  = prompt("Nova descrição");
        String due   = prompt("Nova data de vencimento (dd/MM/yyyy) [" + card.getDueDateFormatted() + "]");
        manager.updateCard(board.getId(), list.getId(), id,
            title.isBlank() ? null : title,
            desc.isBlank()  ? null : desc,
            due.isBlank()   ? null : due);
        ok("Cartão atualizado!");
    }

    static void deleteCard(Board board, TaskList list) {
        header("EXCLUIR CARTÃO");
        list.displayWithCards();
        int id = promptInt("ID do cartão a excluir");
        Card card = list.findCardById(id);
        if (card == null) { warn("Cartão não encontrado."); return; }
        String confirm = prompt("Confirmar exclusão de \"" + card.getTitle() + "\"? (s/n)");
        if (!confirm.equalsIgnoreCase("s")) { info("Cancelado."); return; }
        manager.deleteCard(board.getId(), list.getId(), id);
        ok("Cartão excluído!");
    }

    // ─── UTILITÁRIOS ──────────────────────────────────────────────────────────

    static void banner() {
        System.out.println();
        System.out.println("  ╔════════════════════════════════════════╗");
        System.out.println("  ║     GERENCIADOR DE PROJETOS  v1.0      ║");
        System.out.println("  ╚════════════════════════════════════════╝");
        System.out.println();
    }

    static void printMainMenu() {
        System.out.println("\n  ┌──────────────────────────────────┐");
        System.out.println("  │         MENU PRINCIPAL           │");
        System.out.println("  ├──────────────────────────────────┤");
        System.out.println("  │  [1] Gerenciar Quadros           │");
        System.out.println("  │  [0] Sair                        │");
        System.out.println("  └──────────────────────────────────┘");
    }

    static void header(String title) {
        System.out.println("\n  ══ " + title + " ══");
    }

    static String prompt(String label) {
        System.out.print("  > " + label + ": ");
        return sc.nextLine().trim();
    }

    static int promptInt(String label) {
        while (true) {
            try {
                return Integer.parseInt(prompt(label));
            } catch (NumberFormatException e) {
                warn("Digite um número válido.");
            }
        }
    }

    static void ok(String msg)   { System.out.println("  ✔ " + msg); }
    static void warn(String msg) { System.out.println("  ✘ " + msg); }
    static void info(String msg) { System.out.println("  ℹ " + msg); }
}
