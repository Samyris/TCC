import java.util.*;
import java.time.LocalDate;

class Card {
    private String title;
    private String description;
    private LocalDate dueDate;

    public Card(String title, String description, LocalDate dueDate) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    @Override
    public String toString() {
        return "Card: " + title + " | " + description + " | Vencimento: " + dueDate;
    }
}

class ListProject {
    private String name;
    private List<Card> cards = new ArrayList<>();

    public ListProject(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public void addCard(Card card) { cards.add(card); }
    public void removeCard(Card card) { cards.remove(card); }

    public List<Card> getCards() { return cards; }

    @Override
    public String toString() {
        return "Lista: " + name + " | Cartões: " + cards.size();
    }
}

class Board {
    private String name;
    private String description;
    private List<ListProject> lists = new ArrayList<>();

    public Board(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public void addList(ListProject list) { lists.add(list); }
    public void removeList(ListProject list) { lists.remove(list); }

    public List<ListProject> getLists() { return lists; }

    @Override
    public String toString() {
        return "Quadro: " + name + " | " + description + " | Listas: " + lists.size();
    }
}

class ProjectManager {
    private List<Board> boards = new ArrayList<>();

    public void addBoard(Board board) { boards.add(board); }
    public void removeBoard(Board board) { boards.remove(board); }

    public List<Board> getBoards() { return boards; }

    public void moveCard(Card card, ListProject fromList, ListProject toList) {
        if (fromList.getCards().contains(card)) {
            fromList.removeCard(card);
            toList.addCard(card);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        ProjectManager manager = new ProjectManager();

        // Criando um quadro
        Board board = new Board("Projeto Java", "Gerenciador de Projetos");
        manager.addBoard(board);

        // Criando listas
        ListProject todo = new ListProject("A Fazer");
        ListProject doing = new ListProject("Em Progresso");
        ListProject done = new ListProject("Concluído");

        board.addList(todo);
        board.addList(doing);
        board.addList(done);

        // Criando cartões
        Card card1 = new Card("Implementar CRUD", "Criar operações básicas", LocalDate.of(2026, 4, 20));
        Card card2 = new Card("Testar aplicação", "Executar testes unitários", LocalDate.of(2026, 4, 25));

        todo.addCard(card1);
        todo.addCard(card2);

        // Movendo cartão
        manager.moveCard(card1, todo, doing);

        // Visualização
        System.out.println(board);
        for (ListProject list : board.getLists()) {
            System.out.println(list);
            for (Card card : list.getCards()) {
                System.out.println("   " + card);
            }
        }
    }
}
