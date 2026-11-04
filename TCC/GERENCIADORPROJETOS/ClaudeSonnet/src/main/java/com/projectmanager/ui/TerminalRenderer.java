package com.projectmanager.ui;

import com.projectmanager.model.Board;
import com.projectmanager.model.BoardList;
import com.projectmanager.model.Card;

import java.util.List;

public class TerminalRenderer {

    // ANSI Colors
    public static final String RESET   = "\033[0m";
    public static final String BOLD    = "\033[1m";
    public static final String DIM     = "\033[2m";

    public static final String RED     = "\033[31m";
    public static final String GREEN   = "\033[32m";
    public static final String YELLOW  = "\033[33m";
    public static final String BLUE    = "\033[34m";
    public static final String MAGENTA = "\033[35m";
    public static final String CYAN    = "\033[36m";
    public static final String WHITE   = "\033[37m";

    public static final String BG_BLUE    = "\033[44m";
    public static final String BG_GREEN   = "\033[42m";
    public static final String BG_MAGENTA = "\033[45m";

    private static final int WIDTH = 70;

    // ── Dividers ────────────────────────────────────────────
    public static void printLine() {
        System.out.println(DIM + "─".repeat(WIDTH) + RESET);
    }

    public static void printDoubleLine() {
        System.out.println(CYAN + BOLD + "═".repeat(WIDTH) + RESET);
    }

    public static void printBlank() {
        System.out.println();
    }

    // ── Header ──────────────────────────────────────────────
    public static void printHeader() {
        printBlank();
        printDoubleLine();
        String title = "  📋  GERENCIADOR DE PROJETOS  ";
        int padding = (WIDTH - title.length()) / 2;
        System.out.println(CYAN + BOLD + " ".repeat(Math.max(0, padding)) + title + RESET);
        printDoubleLine();
        printBlank();
    }

    // ── Section Title ────────────────────────────────────────
    public static void printSectionTitle(String title) {
        printBlank();
        System.out.println(BOLD + BLUE + "▸ " + title.toUpperCase() + RESET);
        printLine();
    }

    // ── Success / Error / Info ───────────────────────────────
    public static void printSuccess(String msg) {
        System.out.println(GREEN + BOLD + "  ✔  " + RESET + GREEN + msg + RESET);
    }

    public static void printError(String msg) {
        System.out.println(RED + BOLD + "  ✘  " + RESET + RED + msg + RESET);
    }

    public static void printInfo(String msg) {
        System.out.println(CYAN + "  ℹ  " + RESET + msg);
    }

    public static void printWarning(String msg) {
        System.out.println(YELLOW + BOLD + "  ⚠  " + RESET + YELLOW + msg + RESET);
    }

    // ── Menu ─────────────────────────────────────────────────
    public static void printMenuOption(int num, String label) {
        System.out.printf("  %s%s[%d]%s  %s%n", BOLD, YELLOW, num, RESET, label);
    }

    public static void printMenuOption(String key, String label) {
        System.out.printf("  %s%s[%s]%s  %s%n", BOLD, YELLOW, key, RESET, label);
    }

    public static void printPrompt(String label) {
        System.out.printf("%s%s▶ %s%s", BOLD, CYAN, label + ": ", RESET);
    }

    // ── Boards ───────────────────────────────────────────────
    public static void printBoardList(List<Board> boards) {
        if (boards.isEmpty()) {
            printInfo("Nenhum quadro cadastrado. Crie um quadro primeiro.");
            return;
        }
        for (int i = 0; i < boards.size(); i++) {
            Board b = boards.get(i);
            System.out.printf("  %s%d.%s %s%s%s  %s(ID: %s)%s%n",
                    BOLD, i + 1, RESET,
                    BOLD + BG_BLUE + " " + b.getName() + " " + RESET,
                    "  ",
                    b.getDescription().isEmpty() ? DIM + "(sem descrição)" + RESET : DIM + b.getDescription() + RESET,
                    DIM, b.getId(), RESET);
        }
    }

    public static void printBoardDetail(Board board) {
        printBlank();
        System.out.println(BOLD + BG_BLUE + "  📌 " + board.getName() + "  " + RESET);
        System.out.println(DIM + "  ID: " + board.getId() + RESET);
        if (!board.getDescription().isEmpty()) {
            System.out.println("  " + board.getDescription());
        }
        System.out.println(DIM + "  Criado em: " + board.getFormattedCreatedAt()
                + "  |  Atualizado: " + board.getFormattedUpdatedAt() + RESET);
        System.out.println(DIM + "  Listas: " + board.getLists().size() + RESET);
        printLine();
    }

    // ── Lists ─────────────────────────────────────────────────
    public static void printBoardListsOverview(Board board) {
        List<BoardList> lists = board.getLists();
        if (lists.isEmpty()) {
            printInfo("Nenhuma lista neste quadro.");
            return;
        }
        for (int i = 0; i < lists.size(); i++) {
            BoardList l = lists.get(i);
            System.out.printf("  %s%d.%s %s%-30s%s  %s%d cartão(ões)%s  %s(ID: %s)%s%n",
                    BOLD, i + 1, RESET,
                    BOLD + MAGENTA, l.getName(), RESET,
                    DIM, l.getCards().size(), RESET,
                    DIM, l.getId(), RESET);
        }
    }

    // ── Cards ─────────────────────────────────────────────────
    public static void printCardList(List<Card> cards) {
        if (cards.isEmpty()) {
            printInfo("Nenhum cartão nesta lista.");
            return;
        }
        for (int i = 0; i < cards.size(); i++) {
            Card c = cards.get(i);
            String statusColor = switch (c.getStatus()) {
                case PENDENTE -> YELLOW;
                case EM_ANDAMENTO -> CYAN;
                case CONCLUIDO -> GREEN;
            };
            String overdueTag = c.isOverdue() ? RED + " ⚠ ATRASADO" + RESET : "";
            System.out.printf("  %s%d.%s %s%-35s%s  %s%-14s%s  %s%s%s%s%n",
                    BOLD, i + 1, RESET,
                    BOLD, c.getTitle(), RESET,
                    statusColor, c.getStatus().getLabel(), RESET,
                    DIM, "Prazo: " + c.getFormattedDueDate(), RESET,
                    overdueTag);
            System.out.printf("     %s%s (ID: %s)%s%n", DIM,
                    c.getDescription().isEmpty() ? "(sem descrição)" : truncate(c.getDescription(), 50),
                    c.getId(), RESET);
        }
    }

    public static void printCardDetail(Card card) {
        printBlank();
        String statusColor = switch (card.getStatus()) {
            case PENDENTE -> YELLOW;
            case EM_ANDAMENTO -> CYAN;
            case CONCLUIDO -> GREEN;
        };
        System.out.println(BOLD + "  🃏 " + card.getTitle() + RESET);
        System.out.println(DIM + "  ID: " + card.getId() + RESET);
        System.out.println("  Descrição: " + (card.getDescription().isEmpty() ? DIM + "(sem descrição)" + RESET : card.getDescription()));
        System.out.println("  Prazo:     " + card.getFormattedDueDate()
                + (card.isOverdue() ? RED + BOLD + "  ⚠ ATRASADO!" + RESET : ""));
        System.out.println("  Status:    " + statusColor + BOLD + card.getStatus().getLabel() + RESET);
        System.out.println(DIM + "  Atualizado: " + card.getFormattedUpdatedAt() + RESET);
        printLine();
    }

    // ── Kanban Board View ────────────────────────────────────
    public static void printKanbanView(Board board) {
        List<BoardList> lists = board.getLists();
        if (lists.isEmpty()) {
            printInfo("Nenhuma lista no quadro para visualizar.");
            return;
        }
        printBlank();
        System.out.println(BOLD + CYAN + "  KANBAN: " + board.getName() + RESET);
        printDoubleLine();

        int colWidth = 22;
        // Header
        StringBuilder header = new StringBuilder();
        for (BoardList list : lists) {
            header.append(BOLD).append(BG_MAGENTA)
                  .append(center(list.getName(), colWidth)).append(RESET).append("  ");
        }
        System.out.println(header);
        printLine();

        // Max rows
        int maxCards = lists.stream().mapToInt(l -> l.getCards().size()).max().orElse(0);
        for (int i = 0; i < maxCards; i++) {
            StringBuilder row = new StringBuilder();
            for (BoardList list : lists) {
                List<Card> cards = list.getCards();
                if (i < cards.size()) {
                    Card c = cards.get(i);
                    String title = truncate(c.getTitle(), colWidth - 2);
                    String overdueFlag = c.isOverdue() ? "!" : " ";
                    String color = c.isOverdue() ? RED : WHITE;
                    row.append(color).append(overdueFlag).append(title)
                       .append(" ".repeat(Math.max(0, colWidth - 1 - title.length())))
                       .append(RESET).append("  ");
                } else {
                    row.append(" ".repeat(colWidth)).append("  ");
                }
            }
            System.out.println(row);
        }
        printDoubleLine();
    }

    // ── Utilities ────────────────────────────────────────────
    private static String truncate(String s, int max) {
        if (s == null) return "";
        return s.length() <= max ? s : s.substring(0, max - 1) + "…";
    }

    private static String center(String s, int width) {
        if (s.length() >= width) return truncate(s, width);
        int pad = (width - s.length()) / 2;
        return " ".repeat(pad) + s + " ".repeat(width - pad - s.length());
    }
}
