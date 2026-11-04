package ui;

import model.Board;
import model.Card;
import model.TaskList;
import repository.BoardRepository;
import service.BoardService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {

    private static final String RESET  = "\u001B[0m";
    private static final String BOLD   = "\u001B[1m";
    private static final String CYAN   = "\u001B[36m";
    private static final String GREEN  = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED    = "\u001B[31m";
    private static final String PURPLE = "\u001B[35m";
    private static final String BLUE   = "\u001B[34m";
    private static final String DIM    = "\u001B[2m";

    private final BoardService service;
    private final Scanner scanner;

    public ConsoleUI() {
        this.service = new BoardService(new BoardRepository());
        this.scanner = new Scanner(System.in);
    }

    // ── ENTRY POINT ───────────────────────────────────────

    public void run() {
        clearScreen();
        printBanner();
        boolean running = true;
        while (running) {
            running = showMainMenu();
        }
        println(CYAN + "Até logo!" + RESET);
    }

    // ── MENUS ─────────────────────────────────────────────

    private boolean showMainMenu() {
        printDivider("MENU PRINCIPAL");
        println(BOLD + "  1." + RESET + " Quadros");
        println(BOLD + "  2." + RESET + " Listas");
        println(BOLD + "  3." + RESET + " Cartões");
        println(BOLD + "  0." + RESET + " Sair");
        printLine();

        int opt = readInt("Opção");
        switch (opt) {
            case 1 -> boardMenu();
            case 2 -> listMenuSelectBoard();
            case 3 -> cardMenuSelectBoard();
            case 0 -> { return false; }
            default -> error("Opção inválida.");
        }
        return true;
    }

    // ════════════════════════════════════════════════════════
    //  QUADROS
    // ════════════════════════════════════════════════════════

    private void boardMenu() {
        boolean loop = true;
        while (loop) {
            printDivider("QUADROS");
            println(BOLD + "  1." + RESET + " Criar quadro");
            println(BOLD + "  2." + RESET + " Listar quadros");
            println(BOLD + "  3." + RESET + " Visualizar quadro");
            println(BOLD + "  4." + RESET + " Atualizar quadro");
            println(BOLD + "  5." + RESET + " Excluir quadro");
            println(BOLD + "  0." + RESET + " Voltar");
            printLine();

            switch (readInt("Opção")) {
                case 1 -> createBoard();
                case 2 -> listBoards();
                case 3 -> viewBoard();
                case 4 -> updateBoard();
                case 5 -> deleteBoard();
                case 0 -> loop = false;
                default -> error("Opção inválida.");
            }
        }
    }

    private void createBoard() {
        printDivider("CRIAR QUADRO");
        String name = readString("Nome do quadro");
        String desc = readStringOptional("Descrição (Enter para pular)");
        try {
            Board b = service.createBoard(name, desc);
            success("Quadro criado: " + b);
        } catch (Exception e) { error(e.getMessage()); }
    }

    private void listBoards() {
        printDivider("TODOS OS QUADROS");
        List<Board> boards = service.listBoards();
        if (boards.isEmpty()) { warn("Nenhum quadro cadastrado."); return; }
        boards.forEach(b -> println("  " + CYAN + b + RESET));
    }

    private void viewBoard() {
        printDivider("VISUALIZAR QUADRO");
        listBoards();
        int id = readInt("ID do quadro");
        try {
            Board board = service.getBoard(id);
            printDivider("Quadro: " + board.getName());
            println(BOLD + "Descrição: " + RESET + (board.getDescription().isEmpty() ? DIM + "sem descrição" + RESET : board.getDescription()));
            List<TaskList> lists = board.getLists();
            if (lists.isEmpty()) { warn("  Nenhuma lista neste quadro."); return; }
            for (TaskList list : lists) {
                println("\n  " + PURPLE + BOLD + "▶ " + list.getName() + RESET + DIM + " (Lista ID: " + list.getId() + ")" + RESET);
                List<Card> cards = list.getCards();
                if (cards.isEmpty()) {
                    println("    " + DIM + "  (sem cartões)" + RESET);
                } else {
                    for (Card c : cards) {
                        println("    " + YELLOW + "• " + RESET + c);
                    }
                }
            }
        } catch (Exception e) { error(e.getMessage()); }
    }

    private void updateBoard() {
        printDivider("ATUALIZAR QUADRO");
        listBoards();
        int id = readInt("ID do quadro");
        try {
            Board b = service.getBoard(id);
            println(DIM + "  Atual: " + b + RESET);
            String name = readStringOptional("Novo nome (Enter para manter \"" + b.getName() + "\")");
            String desc = readStringOptional("Nova descrição (Enter para manter)");
            service.updateBoard(id, name.isEmpty() ? null : name, desc.isEmpty() ? null : desc);
            success("Quadro atualizado: " + service.getBoard(id));
        } catch (Exception e) { error(e.getMessage()); }
    }

    private void deleteBoard() {
        printDivider("EXCLUIR QUADRO");
        listBoards();
        int id = readInt("ID do quadro a excluir");
        if (!confirm("Excluir o quadro ID " + id + " e TODAS as suas listas/cartões?")) {
            warn("Operação cancelada."); return;
        }
        try {
            service.deleteBoard(id);
            success("Quadro ID " + id + " excluído.");
        } catch (Exception e) { error(e.getMessage()); }
    }

    // ════════════════════════════════════════════════════════
    //  LISTAS
    // ════════════════════════════════════════════════════════

    private void listMenuSelectBoard() {
        printDivider("LISTAS — Selecione um Quadro");
        listBoards();
        if (service.listBoards().isEmpty()) return;
        int boardId = readInt("ID do quadro");
        try {
            service.getBoard(boardId);
            listMenu(boardId);
        } catch (Exception e) { error(e.getMessage()); }
    }

    private void listMenu(int boardId) {
        Board board = service.getBoard(boardId);
        boolean loop = true;
        while (loop) {
            printDivider("LISTAS — " + board.getName());
            println(BOLD + "  1." + RESET + " Criar lista");
            println(BOLD + "  2." + RESET + " Listar listas");
            println(BOLD + "  3." + RESET + " Atualizar lista");
            println(BOLD + "  4." + RESET + " Excluir lista");
            println(BOLD + "  0." + RESET + " Voltar");
            printLine();

            switch (readInt("Opção")) {
                case 1 -> createList(boardId);
                case 2 -> listLists(boardId);
                case 3 -> updateList(boardId);
                case 4 -> deleteList(boardId);
                case 0 -> loop = false;
                default -> error("Opção inválida.");
            }
        }
    }

    private void createList(int boardId) {
        printDivider("CRIAR LISTA");
        String name = readString("Nome da lista");
        try {
            TaskList l = service.createList(boardId, name);
            success("Lista criada: " + l);
        } catch (Exception e) { error(e.getMessage()); }
    }

    private void listLists(int boardId) {
        printDivider("LISTAS DO QUADRO");
        List<TaskList> lists = service.listTaskLists(boardId);
        if (lists.isEmpty()) { warn("Nenhuma lista neste quadro."); return; }
        lists.forEach(l -> println("  " + PURPLE + l + RESET));
    }

    private void updateList(int boardId) {
        printDivider("ATUALIZAR LISTA");
        listLists(boardId);
        int listId = readInt("ID da lista");
        try {
            TaskList l = service.getList(boardId, listId);
            String name = readString("Novo nome (atual: \"" + l.getName() + "\")");
            service.updateList(boardId, listId, name);
            success("Lista atualizada: " + service.getList(boardId, listId));
        } catch (Exception e) { error(e.getMessage()); }
    }

    private void deleteList(int boardId) {
        printDivider("EXCLUIR LISTA");
        listLists(boardId);
        int listId = readInt("ID da lista a excluir");
        if (!confirm("Excluir a lista ID " + listId + " e TODOS os seus cartões?")) {
            warn("Operação cancelada."); return;
        }
        try {
            service.deleteList(boardId, listId);
            success("Lista ID " + listId + " excluída.");
        } catch (Exception e) { error(e.getMessage()); }
    }

    // ════════════════════════════════════════════════════════
    //  CARTÕES
    // ════════════════════════════════════════════════════════

    private void cardMenuSelectBoard() {
        printDivider("CARTÕES — Selecione um Quadro");
        listBoards();
        if (service.listBoards().isEmpty()) return;
        int boardId = readInt("ID do quadro");
        try {
            service.getBoard(boardId);
            cardMenuSelectList(boardId);
        } catch (Exception e) { error(e.getMessage()); }
    }

    private void cardMenuSelectList(int boardId) {
        printDivider("CARTÕES — Selecione uma Lista");
        listLists(boardId);
        if (service.listTaskLists(boardId).isEmpty()) return;
        int listId = readInt("ID da lista");
        try {
            service.getList(boardId, listId);
            cardMenu(boardId, listId);
        } catch (Exception e) { error(e.getMessage()); }
    }

    private void cardMenu(int boardId, int listId) {
        Board board = service.getBoard(boardId);
        TaskList list = service.getList(boardId, listId);
        boolean loop = true;
        while (loop) {
            printDivider("CARTÕES — " + board.getName() + " / " + list.getName());
            println(BOLD + "  1." + RESET + " Criar cartão");
            println(BOLD + "  2." + RESET + " Listar cartões");
            println(BOLD + "  3." + RESET + " Atualizar cartão");
            println(BOLD + "  4." + RESET + " Excluir cartão");
            println(BOLD + "  5." + RESET + " Mover cartão para outra lista");
            println(BOLD + "  0." + RESET + " Voltar");
            printLine();

            switch (readInt("Opção")) {
                case 1 -> createCard(boardId, listId);
                case 2 -> listCards(boardId, listId);
                case 3 -> updateCard(boardId, listId);
                case 4 -> deleteCard(boardId, listId);
                case 5 -> moveCard(boardId, listId);
                case 0 -> loop = false;
                default -> error("Opção inválida.");
            }
        }
    }

    private void createCard(int boardId, int listId) {
        printDivider("CRIAR CARTÃO");
        String title = readString("Título do cartão");
        String desc  = readStringOptional("Descrição (Enter para pular)");
        LocalDate due = readDate("Data de vencimento (dd/MM/yyyy, Enter para pular)");
        try {
            Card c = service.createCard(boardId, listId, title, desc, due);
            success("Cartão criado: " + c);
        } catch (Exception e) { error(e.getMessage()); }
    }

    private void listCards(int boardId, int listId) {
        printDivider("CARTÕES DA LISTA");
        List<Card> cards = service.listCards(boardId, listId);
        if (cards.isEmpty()) { warn("Nenhum cartão nesta lista."); return; }
        cards.forEach(c -> println("  " + YELLOW + c + RESET));
    }

    private void updateCard(int boardId, int listId) {
        printDivider("ATUALIZAR CARTÃO");
        listCards(boardId, listId);
        int cardId = readInt("ID do cartão");
        try {
            Card c = service.getCard(boardId, listId, cardId);
            println(DIM + "  Atual: " + c + RESET);
            String title = readStringOptional("Novo título (Enter para manter \"" + c.getTitle() + "\")");
            String desc  = readStringOptional("Nova descrição (Enter para manter)");
            String dateStr = readStringOptional("Nova data de vencimento (dd/MM/yyyy, Enter para manter)");
            LocalDate due = c.getDueDate();
            if (!dateStr.isBlank()) due = parseDate(dateStr);
            service.updateCard(boardId, listId, cardId,
                    title.isBlank() ? null : title,
                    desc,
                    due);
            success("Cartão atualizado: " + service.getCard(boardId, listId, cardId));
        } catch (Exception e) { error(e.getMessage()); }
    }

    private void deleteCard(int boardId, int listId) {
        printDivider("EXCLUIR CARTÃO");
        listCards(boardId, listId);
        int cardId = readInt("ID do cartão a excluir");
        if (!confirm("Excluir o cartão ID " + cardId + "?")) {
            warn("Operação cancelada."); return;
        }
        try {
            service.deleteCard(boardId, listId, cardId);
            success("Cartão ID " + cardId + " excluído.");
        } catch (Exception e) { error(e.getMessage()); }
    }

    private void moveCard(int boardId, int fromListId) {
        printDivider("MOVER CARTÃO");
        listCards(boardId, fromListId);
        int cardId = readInt("ID do cartão a mover");
        println("\n" + DIM + "Listas disponíveis no quadro:" + RESET);
        service.listTaskLists(boardId).forEach(l -> println("  " + PURPLE + l + RESET));
        int toListId = readInt("ID da lista de destino");
        try {
            service.moveCard(boardId, fromListId, cardId, toListId);
            TaskList dest = service.getList(boardId, toListId);
            success("Cartão ID " + cardId + " movido para a lista \"" + dest.getName() + "\".");
        } catch (Exception e) { error(e.getMessage()); }
    }

    // ── I/O HELPERS ───────────────────────────────────────

    private String readString(String prompt) {
        String val = "";
        while (val.isBlank()) {
            System.out.print(BOLD + BLUE + "  → " + prompt + ": " + RESET);
            val = scanner.nextLine().trim();
            if (val.isBlank()) error("Campo obrigatório.");
        }
        return val;
    }

    private String readStringOptional(String prompt) {
        System.out.print(DIM + BLUE + "  → " + prompt + ": " + RESET);
        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(BOLD + CYAN + "  » " + prompt + ": " + RESET);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                error("Digite um número válido.");
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(DIM + BLUE + "  → " + prompt + ": " + RESET);
            String line = scanner.nextLine().trim();
            if (line.isBlank()) return null;
            try {
                return Card.parseDate(line);
            } catch (DateTimeParseException e) {
                error("Formato inválido. Use dd/MM/yyyy.");
            }
        }
    }

    private LocalDate parseDate(String s) {
        try { return Card.parseDate(s); }
        catch (DateTimeParseException e) { error("Data inválida, mantendo anterior."); return null; }
    }

    private boolean confirm(String msg) {
        System.out.print(RED + "  ⚠ " + msg + " (s/N): " + RESET);
        String ans = scanner.nextLine().trim();
        return ans.equalsIgnoreCase("s");
    }

    // ── PRINT HELPERS ─────────────────────────────────────

    private void println(String s) { System.out.println(s); }
    private void printLine() { System.out.println(DIM + "  " + "─".repeat(50) + RESET); }

    private void printDivider(String title) {
        System.out.println();
        System.out.println(BOLD + CYAN + "  ╔══ " + title + " ══╗" + RESET);
        System.out.println();
    }

    private void success(String msg) { System.out.println("\n  " + GREEN + "✔ " + msg + RESET + "\n"); }
    private void warn(String msg)    { System.out.println("\n  " + YELLOW + "⚠ " + msg + RESET + "\n"); }
    private void error(String msg)   { System.out.println("\n  " + RED + "✖ " + msg + RESET + "\n"); }

    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void printBanner() {
        println(PURPLE + BOLD);
        println("  ██╗  ██╗ █████╗ ███╗  ██╗███████╗██╗      ██████╗ ██╗    ██╗");
        println("  ██║ ██╔╝██╔══██╗████╗ ██║██╔════╝██║     ██╔═══██╗██║    ██║");
        println("  █████╔╝ ███████║██╔██╗██║█████╗  ██║     ██║   ██║██║ █╗ ██║");
        println("  ██╔═██╗ ██╔══██║██║╚████║██╔══╝  ██║     ██║   ██║██║███╗██║");
        println("  ██║  ██╗██║  ██║██║  ╚███║██║     ███████╗╚██████╔╝╚███╔███╔╝");
        println("  ╚═╝  ╚═╝╚═╝  ╚═╝╚═╝   ╚══╝╚═╝     ╚══════╝ ╚═════╝  ╚══╝╚══╝ ");
        println(RESET);
        println(DIM + "  Gerenciador de Projetos Kanban — Java CLI" + RESET);
        println();
    }
}
