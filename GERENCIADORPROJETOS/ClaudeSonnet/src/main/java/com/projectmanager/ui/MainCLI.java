package com.projectmanager.ui;

import com.projectmanager.model.Board;
import com.projectmanager.model.BoardList;
import com.projectmanager.model.Card;
import com.projectmanager.service.ProjectService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class MainCLI {

    private final ProjectService service;
    private final Scanner scanner;
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public MainCLI() {
        this.service = new ProjectService();
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        TerminalRenderer.printHeader();
        boolean running = true;
        while (running) {
            printMainMenu();
            String choice = readInput("Opção");
            switch (choice) {
                case "1" -> boardsMenu();
                case "0" -> {
                    TerminalRenderer.printBlank();
                    TerminalRenderer.printInfo("Encerrando o Gerenciador de Projetos. Até logo!");
                    TerminalRenderer.printBlank();
                    running = false;
                }
                default -> TerminalRenderer.printError("Opção inválida. Tente novamente.");
            }
        }
    }

    // ══════════════════════════════════════════════════════════
    //  MAIN MENU
    // ══════════════════════════════════════════════════════════
    private void printMainMenu() {
        TerminalRenderer.printSectionTitle("Menu Principal");
        TerminalRenderer.printMenuOption(1, "Gerenciar Quadros");
        TerminalRenderer.printMenuOption(0, "Sair");
        TerminalRenderer.printBlank();
    }

    // ══════════════════════════════════════════════════════════
    //  BOARDS MENU
    // ══════════════════════════════════════════════════════════
    private void boardsMenu() {
        boolean back = false;
        while (!back) {
            TerminalRenderer.printSectionTitle("Quadros");
            TerminalRenderer.printMenuOption(1, "Criar novo quadro");
            TerminalRenderer.printMenuOption(2, "Listar todos os quadros");
            TerminalRenderer.printMenuOption(3, "Visualizar quadro (detalhes + kanban)");
            TerminalRenderer.printMenuOption(4, "Atualizar quadro");
            TerminalRenderer.printMenuOption(5, "Excluir quadro");
            TerminalRenderer.printMenuOption(6, "Gerenciar listas de um quadro");
            TerminalRenderer.printMenuOption(0, "Voltar");
            TerminalRenderer.printBlank();

            String choice = readInput("Opção");
            switch (choice) {
                case "1" -> createBoard();
                case "2" -> listBoards();
                case "3" -> viewBoard();
                case "4" -> updateBoard();
                case "5" -> deleteBoard();
                case "6" -> selectBoardForLists();
                case "0" -> back = true;
                default -> TerminalRenderer.printError("Opção inválida.");
            }
        }
    }

    private void createBoard() {
        TerminalRenderer.printSectionTitle("Criar Quadro");
        String name = readInput("Nome do quadro");
        String desc = readInput("Descrição (opcional, Enter para pular)");
        try {
            Board board = service.createBoard(name, desc);
            TerminalRenderer.printSuccess("Quadro criado com sucesso!");
            TerminalRenderer.printBoardDetail(board);
        } catch (IllegalArgumentException e) {
            TerminalRenderer.printError(e.getMessage());
        }
    }

    private void listBoards() {
        TerminalRenderer.printSectionTitle("Todos os Quadros");
        List<Board> boards = service.getAllBoards();
        TerminalRenderer.printBoardList(boards);
    }

    private void viewBoard() {
        TerminalRenderer.printSectionTitle("Visualizar Quadro");
        listBoards();
        if (service.getAllBoards().isEmpty()) return;
        String id = readInput("ID do quadro");
        Optional<Board> opt = service.getBoardById(id);
        if (opt.isEmpty()) {
            TerminalRenderer.printError("Quadro não encontrado.");
            return;
        }
        Board board = opt.get();
        TerminalRenderer.printBoardDetail(board);
        TerminalRenderer.printKanbanView(board);
    }

    private void updateBoard() {
        TerminalRenderer.printSectionTitle("Atualizar Quadro");
        listBoards();
        if (service.getAllBoards().isEmpty()) return;
        String id = readInput("ID do quadro a atualizar");
        Optional<Board> opt = service.getBoardById(id);
        if (opt.isEmpty()) {
            TerminalRenderer.printError("Quadro não encontrado.");
            return;
        }
        Board current = opt.get();
        TerminalRenderer.printInfo("Deixe em branco para manter o valor atual.");
        System.out.println(TerminalRenderer.DIM + "  Nome atual: " + current.getName() + TerminalRenderer.RESET);
        String name = readInput("Novo nome (atual: \"" + current.getName() + "\")");
        String desc = readInput("Nova descrição (atual: \"" + current.getDescription() + "\")");
        try {
            Board updated = service.updateBoard(id,
                    name.isBlank() ? null : name,
                    desc.isBlank() ? null : desc);
            TerminalRenderer.printSuccess("Quadro atualizado com sucesso!");
            TerminalRenderer.printBoardDetail(updated);
        } catch (IllegalArgumentException e) {
            TerminalRenderer.printError(e.getMessage());
        }
    }

    private void deleteBoard() {
        TerminalRenderer.printSectionTitle("Excluir Quadro");
        listBoards();
        if (service.getAllBoards().isEmpty()) return;
        String id = readInput("ID do quadro a excluir");
        Optional<Board> opt = service.getBoardById(id);
        if (opt.isEmpty()) {
            TerminalRenderer.printError("Quadro não encontrado.");
            return;
        }
        Board board = opt.get();
        TerminalRenderer.printWarning("Você está prestes a excluir o quadro \"" + board.getName()
                + "\" e todas as suas listas e cartões!");
        String confirm = readInput("Digite CONFIRMAR para prosseguir");
        if (!confirm.equalsIgnoreCase("CONFIRMAR")) {
            TerminalRenderer.printInfo("Operação cancelada.");
            return;
        }
        try {
            service.deleteBoard(id);
            TerminalRenderer.printSuccess("Quadro excluído com sucesso.");
        } catch (IllegalArgumentException e) {
            TerminalRenderer.printError(e.getMessage());
        }
    }

    private void selectBoardForLists() {
        TerminalRenderer.printSectionTitle("Selecionar Quadro");
        listBoards();
        if (service.getAllBoards().isEmpty()) return;
        String boardId = readInput("ID do quadro");
        Optional<Board> opt = service.getBoardById(boardId);
        if (opt.isEmpty()) {
            TerminalRenderer.printError("Quadro não encontrado.");
            return;
        }
        listsMenu(opt.get());
    }

    // ══════════════════════════════════════════════════════════
    //  LISTS MENU
    // ══════════════════════════════════════════════════════════
    private void listsMenu(Board board) {
        boolean back = false;
        while (!back) {
            TerminalRenderer.printBlank();
            System.out.println(TerminalRenderer.BOLD + TerminalRenderer.CYAN
                    + "  📌 Quadro: " + board.getName() + TerminalRenderer.RESET);
            TerminalRenderer.printSectionTitle("Gerenciar Listas");
            TerminalRenderer.printMenuOption(1, "Criar nova lista");
            TerminalRenderer.printMenuOption(2, "Ver todas as listas");
            TerminalRenderer.printMenuOption(3, "Atualizar lista");
            TerminalRenderer.printMenuOption(4, "Excluir lista");
            TerminalRenderer.printMenuOption(5, "Gerenciar cartões de uma lista");
            TerminalRenderer.printMenuOption(0, "Voltar");
            TerminalRenderer.printBlank();

            String choice = readInput("Opção");
            switch (choice) {
                case "1" -> createList(board);
                case "2" -> viewLists(board);
                case "3" -> updateList(board);
                case "4" -> deleteList(board);
                case "5" -> selectListForCards(board);
                case "0" -> back = true;
                default -> TerminalRenderer.printError("Opção inválida.");
            }
        }
    }

    private void createList(Board board) {
        TerminalRenderer.printSectionTitle("Criar Lista");
        String name = readInput("Nome da lista");
        try {
            BoardList list = service.createList(board.getId(), name);
            TerminalRenderer.printSuccess("Lista \"" + list.getName() + "\" criada com sucesso! (ID: " + list.getId() + ")");
        } catch (IllegalArgumentException e) {
            TerminalRenderer.printError(e.getMessage());
        }
    }

    private void viewLists(Board board) {
        TerminalRenderer.printSectionTitle("Listas do Quadro: " + board.getName());
        TerminalRenderer.printBoardListsOverview(board);
    }

    private void updateList(Board board) {
        TerminalRenderer.printSectionTitle("Atualizar Lista");
        viewLists(board);
        if (board.getLists().isEmpty()) return;
        String listId = readInput("ID da lista a atualizar");
        String newName = readInput("Novo nome da lista");
        try {
            BoardList updated = service.updateList(board.getId(), listId, newName);
            TerminalRenderer.printSuccess("Lista renomeada para \"" + updated.getName() + "\" com sucesso!");
        } catch (IllegalArgumentException e) {
            TerminalRenderer.printError(e.getMessage());
        }
    }

    private void deleteList(Board board) {
        TerminalRenderer.printSectionTitle("Excluir Lista");
        viewLists(board);
        if (board.getLists().isEmpty()) return;
        String listId = readInput("ID da lista a excluir");
        Optional<BoardList> opt = board.getLists().stream()
                .filter(l -> l.getId().equalsIgnoreCase(listId)).findFirst();
        if (opt.isEmpty()) {
            TerminalRenderer.printError("Lista não encontrada.");
            return;
        }
        TerminalRenderer.printWarning("Todos os cartões da lista \"" + opt.get().getName() + "\" serão excluídos!");
        String confirm = readInput("Digite CONFIRMAR para prosseguir");
        if (!confirm.equalsIgnoreCase("CONFIRMAR")) {
            TerminalRenderer.printInfo("Operação cancelada.");
            return;
        }
        try {
            service.deleteList(board.getId(), listId);
            TerminalRenderer.printSuccess("Lista excluída com sucesso.");
        } catch (IllegalArgumentException e) {
            TerminalRenderer.printError(e.getMessage());
        }
    }

    private void selectListForCards(Board board) {
        TerminalRenderer.printSectionTitle("Selecionar Lista");
        viewLists(board);
        if (board.getLists().isEmpty()) return;
        String listId = readInput("ID da lista");
        Optional<BoardList> opt = board.getLists().stream()
                .filter(l -> l.getId().equalsIgnoreCase(listId)).findFirst();
        if (opt.isEmpty()) {
            TerminalRenderer.printError("Lista não encontrada.");
            return;
        }
        cardsMenu(board, opt.get());
    }

    // ══════════════════════════════════════════════════════════
    //  CARDS MENU
    // ══════════════════════════════════════════════════════════
    private void cardsMenu(Board board, BoardList list) {
        boolean back = false;
        while (!back) {
            TerminalRenderer.printBlank();
            System.out.println(TerminalRenderer.BOLD + TerminalRenderer.CYAN
                    + "  📋 Quadro: " + board.getName()
                    + "  ›  📝 Lista: " + list.getName() + TerminalRenderer.RESET);
            TerminalRenderer.printSectionTitle("Gerenciar Cartões");
            TerminalRenderer.printMenuOption(1, "Criar novo cartão");
            TerminalRenderer.printMenuOption(2, "Ver todos os cartões");
            TerminalRenderer.printMenuOption(3, "Ver detalhes de um cartão");
            TerminalRenderer.printMenuOption(4, "Atualizar cartão");
            TerminalRenderer.printMenuOption(5, "Excluir cartão");
            TerminalRenderer.printMenuOption(6, "Mover cartão para outra lista");
            TerminalRenderer.printMenuOption(0, "Voltar");
            TerminalRenderer.printBlank();

            String choice = readInput("Opção");
            switch (choice) {
                case "1" -> createCard(board, list);
                case "2" -> viewCards(list);
                case "3" -> viewCardDetail(list);
                case "4" -> updateCard(list);
                case "5" -> deleteCard(list);
                case "6" -> moveCard(board, list);
                case "0" -> back = true;
                default -> TerminalRenderer.printError("Opção inválida.");
            }
        }
    }

    private void createCard(Board board, BoardList list) {
        TerminalRenderer.printSectionTitle("Criar Cartão");
        String title = readInput("Título do cartão");
        String desc  = readInput("Descrição (opcional, Enter para pular)");
        String dateStr = readInput("Data de vencimento (dd/MM/yyyy, Enter para pular)");
        LocalDate dueDate = parseDate(dateStr);
        try {
            Card card = service.createCard(board.getId(), list.getId(), title, desc, dueDate);
            TerminalRenderer.printSuccess("Cartão criado com sucesso!");
            TerminalRenderer.printCardDetail(card);
        } catch (IllegalArgumentException e) {
            TerminalRenderer.printError(e.getMessage());
        }
    }

    private void viewCards(BoardList list) {
        TerminalRenderer.printSectionTitle("Cartões: " + list.getName());
        TerminalRenderer.printCardList(list.getCards());
    }

    private void viewCardDetail(BoardList list) {
        TerminalRenderer.printSectionTitle("Detalhe do Cartão");
        viewCards(list);
        if (list.getCards().isEmpty()) return;
        String cardId = readInput("ID do cartão");
        Optional<Card> opt = list.getCards().stream()
                .filter(c -> c.getId().equalsIgnoreCase(cardId)).findFirst();
        if (opt.isEmpty()) {
            TerminalRenderer.printError("Cartão não encontrado.");
            return;
        }
        TerminalRenderer.printCardDetail(opt.get());
    }

    private void updateCard(BoardList list) {
        TerminalRenderer.printSectionTitle("Atualizar Cartão");
        viewCards(list);
        if (list.getCards().isEmpty()) return;
        String cardId = readInput("ID do cartão a atualizar");
        Optional<Card> opt = list.getCards().stream()
                .filter(c -> c.getId().equalsIgnoreCase(cardId)).findFirst();
        if (opt.isEmpty()) {
            TerminalRenderer.printError("Cartão não encontrado.");
            return;
        }
        Card current = opt.get();
        TerminalRenderer.printInfo("Deixe em branco para manter o valor atual.");

        String newTitle   = readInput("Novo título (atual: \"" + current.getTitle() + "\")");
        String newDesc    = readInput("Nova descrição (atual: \"" + current.getDescription() + "\")");
        String newDateStr = readInput("Nova data de vencimento dd/MM/yyyy (atual: " + current.getFormattedDueDate() + ")");
        String newStatus  = readStatusInput(current.getStatus());

        LocalDate newDate = newDateStr.isBlank() ? null : parseDate(newDateStr);
        Card.CardStatus status = parseStatus(newStatus);

        try {
            Card updated = service.updateCard(list.getId(), cardId,
                    newTitle.isBlank() ? null : newTitle,
                    newDesc.isBlank() ? null : newDesc,
                    newDate, status);
            TerminalRenderer.printSuccess("Cartão atualizado com sucesso!");
            TerminalRenderer.printCardDetail(updated);
        } catch (IllegalArgumentException e) {
            TerminalRenderer.printError(e.getMessage());
        }
    }

    private void deleteCard(BoardList list) {
        TerminalRenderer.printSectionTitle("Excluir Cartão");
        viewCards(list);
        if (list.getCards().isEmpty()) return;
        String cardId = readInput("ID do cartão a excluir");
        Optional<Card> opt = list.getCards().stream()
                .filter(c -> c.getId().equalsIgnoreCase(cardId)).findFirst();
        if (opt.isEmpty()) {
            TerminalRenderer.printError("Cartão não encontrado.");
            return;
        }
        TerminalRenderer.printWarning("Excluindo cartão: \"" + opt.get().getTitle() + "\"");
        String confirm = readInput("Digite CONFIRMAR para prosseguir");
        if (!confirm.equalsIgnoreCase("CONFIRMAR")) {
            TerminalRenderer.printInfo("Operação cancelada.");
            return;
        }
        try {
            service.deleteCard(list.getId(), cardId);
            TerminalRenderer.printSuccess("Cartão excluído com sucesso.");
        } catch (IllegalArgumentException e) {
            TerminalRenderer.printError(e.getMessage());
        }
    }

    private void moveCard(Board board, BoardList currentList) {
        TerminalRenderer.printSectionTitle("Mover Cartão");
        viewCards(currentList);
        if (currentList.getCards().isEmpty()) return;
        String cardId = readInput("ID do cartão a mover");

        TerminalRenderer.printBlank();
        TerminalRenderer.printInfo("Listas disponíveis no quadro \"" + board.getName() + "\":");
        TerminalRenderer.printBoardListsOverview(board);

        String targetListId = readInput("ID da lista destino");
        try {
            service.moveCard(cardId, targetListId, board.getId());
            TerminalRenderer.printSuccess("Cartão movido com sucesso!");
        } catch (IllegalArgumentException e) {
            TerminalRenderer.printError(e.getMessage());
        }
    }

    // ══════════════════════════════════════════════════════════
    //  HELPERS
    // ══════════════════════════════════════════════════════════
    private String readInput(String prompt) {
        TerminalRenderer.printPrompt(prompt);
        return scanner.nextLine().trim();
    }

    private LocalDate parseDate(String dateStr) {
        if (dateStr == null || dateStr.isBlank()) return null;
        try {
            return LocalDate.parse(dateStr.trim(), DATE_FMT);
        } catch (DateTimeParseException e) {
            TerminalRenderer.printWarning("Data inválida \"" + dateStr + "\", prazo não definido.");
            return null;
        }
    }

    private String readStatusInput(Card.CardStatus current) {
        TerminalRenderer.printBlank();
        System.out.println(TerminalRenderer.DIM + "  Status atual: " + current.getLabel() + TerminalRenderer.RESET);
        System.out.println("  Opções de status:");
        TerminalRenderer.printMenuOption(1, "Pendente");
        TerminalRenderer.printMenuOption(2, "Em Andamento");
        TerminalRenderer.printMenuOption(3, "Concluído");
        TerminalRenderer.printMenuOption("Enter", "Manter atual");
        return readInput("Novo status");
    }

    private Card.CardStatus parseStatus(String input) {
        return switch (input) {
            case "1" -> Card.CardStatus.PENDENTE;
            case "2" -> Card.CardStatus.EM_ANDAMENTO;
            case "3" -> Card.CardStatus.CONCLUIDO;
            default  -> null;
        };
    }
}
