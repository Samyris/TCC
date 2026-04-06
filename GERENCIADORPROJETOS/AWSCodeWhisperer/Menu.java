import java.util.Scanner;

public class Menu {
    private final Scanner sc = new Scanner(System.in);
    private final BoardService boardService = new BoardService();
    private final ListService listService = new ListService();
    private final CardService cardService = new CardService();

    public void start() {
        int opt;
        do {
            System.out.println("\n=== GERENCIADOR DE PROJETOS ===");
            System.out.println("1. Criar quadro");
            System.out.println("2. Listar quadros");
            System.out.println("3. Atualizar quadro");
            System.out.println("4. Excluir quadro");
            System.out.println("5. Gerenciar listas de um quadro");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            opt = Integer.parseInt(sc.nextLine());
            switch (opt) {
                case 1 -> createBoard();
                case 2 -> listBoards();
                case 3 -> updateBoard();
                case 4 -> deleteBoard();
                case 5 -> selectBoardForLists();
            }
        } while (opt != 0);
    }

    private void createBoard() {
        System.out.print("Nome: "); String name = sc.nextLine();
        System.out.print("Descrição: "); String desc = sc.nextLine();
        System.out.println("Quadro criado: " + boardService.create(name, desc));
    }

    private void listBoards() {
        var boards = boardService.findAll();
        if (boards.isEmpty()) { System.out.println("Nenhum quadro cadastrado."); return; }
        boards.forEach(System.out::println);
    }

    private void updateBoard() {
        System.out.print("ID do quadro: "); int id = Integer.parseInt(sc.nextLine());
        System.out.print("Novo nome: "); String name = sc.nextLine();
        System.out.print("Nova descrição: "); String desc = sc.nextLine();
        System.out.println(boardService.update(id, name, desc) ? "Atualizado." : "Quadro não encontrado.");
    }

    private void deleteBoard() {
        System.out.print("ID do quadro: "); int id = Integer.parseInt(sc.nextLine());
        System.out.println(boardService.delete(id) ? "Excluído." : "Quadro não encontrado.");
    }

    private void selectBoardForLists() {
        listBoards();
        System.out.print("ID do quadro: "); int id = Integer.parseInt(sc.nextLine());
        boardService.findById(id).ifPresentOrElse(this::boardMenu, () -> System.out.println("Quadro não encontrado."));
    }

    private void boardMenu(Board board) {
        int opt;
        do {
            System.out.println("\n--- Quadro: " + board.getName() + " ---");
            System.out.println("1. Criar lista");
            System.out.println("2. Listar listas");
            System.out.println("3. Atualizar lista");
            System.out.println("4. Excluir lista");
            System.out.println("5. Gerenciar cartões de uma lista");
            System.out.println("6. Mover cartão entre listas");
            System.out.println("0. Voltar");
            System.out.print("Opção: ");
            opt = Integer.parseInt(sc.nextLine());
            switch (opt) {
                case 1 -> createList(board);
                case 2 -> listLists(board);
                case 3 -> updateList(board);
                case 4 -> deleteList(board);
                case 5 -> selectListForCards(board);
                case 6 -> moveCard(board);
            }
        } while (opt != 0);
    }

    private void createList(Board board) {
        System.out.print("Nome da lista: "); String name = sc.nextLine();
        System.out.println("Lista criada: " + listService.create(board, name));
    }

    private void listLists(Board board) {
        var lists = listService.findAll(board);
        if (lists.isEmpty()) { System.out.println("Nenhuma lista."); return; }
        lists.forEach(System.out::println);
    }

    private void updateList(Board board) {
        System.out.print("ID da lista: "); int id = Integer.parseInt(sc.nextLine());
        System.out.print("Novo nome: "); String name = sc.nextLine();
        System.out.println(listService.update(board, id, name) ? "Atualizado." : "Lista não encontrada.");
    }

    private void deleteList(Board board) {
        System.out.print("ID da lista: "); int id = Integer.parseInt(sc.nextLine());
        System.out.println(listService.delete(board, id) ? "Excluído." : "Lista não encontrada.");
    }

    private void selectListForCards(Board board) {
        listLists(board);
        System.out.print("ID da lista: "); int id = Integer.parseInt(sc.nextLine());
        listService.findById(board, id).ifPresentOrElse(this::listMenu, () -> System.out.println("Lista não encontrada."));
    }

    private void listMenu(BoardList list) {
        int opt;
        do {
            System.out.println("\n--- Lista: " + list.getName() + " ---");
            System.out.println("1. Criar cartão");
            System.out.println("2. Listar cartões");
            System.out.println("3. Atualizar cartão");
            System.out.println("4. Excluir cartão");
            System.out.println("0. Voltar");
            System.out.print("Opção: ");
            opt = Integer.parseInt(sc.nextLine());
            switch (opt) {
                case 1 -> createCard(list);
                case 2 -> listCards(list);
                case 3 -> updateCard(list);
                case 4 -> deleteCard(list);
            }
        } while (opt != 0);
    }

    private void createCard(BoardList list) {
        System.out.print("Título: "); String title = sc.nextLine();
        System.out.print("Descrição: "); String desc = sc.nextLine();
        System.out.print("Data de vencimento (dd/MM/yyyy): "); String due = sc.nextLine();
        System.out.println("Cartão criado: " + cardService.create(list, title, desc, due));
    }

    private void listCards(BoardList list) {
        var cards = cardService.findAll(list);
        if (cards.isEmpty()) { System.out.println("Nenhum cartão."); return; }
        cards.forEach(System.out::println);
    }

    private void updateCard(BoardList list) {
        System.out.print("ID do cartão: "); int id = Integer.parseInt(sc.nextLine());
        System.out.print("Novo título: "); String title = sc.nextLine();
        System.out.print("Nova descrição: "); String desc = sc.nextLine();
        System.out.print("Nova data de vencimento: "); String due = sc.nextLine();
        System.out.println(cardService.update(list, id, title, desc, due) ? "Atualizado." : "Cartão não encontrado.");
    }

    private void deleteCard(BoardList list) {
        System.out.print("ID do cartão: "); int id = Integer.parseInt(sc.nextLine());
        System.out.println(cardService.delete(list, id) ? "Excluído." : "Cartão não encontrado.");
    }

    private void moveCard(Board board) {
        listLists(board);
        System.out.print("ID da lista de origem: "); int fromId = Integer.parseInt(sc.nextLine());
        listService.findById(board, fromId).ifPresent(from -> {
            listCards(from);
            System.out.print("ID do cartão: "); int cardId = Integer.parseInt(sc.nextLine());
            System.out.print("ID da lista de destino: "); int toId = Integer.parseInt(sc.nextLine());
            System.out.println(cardService.move(board, cardId, fromId, toId) ? "Cartão movido." : "Erro ao mover cartão.");
        });
    }
}
