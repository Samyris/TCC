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

    // Getters e Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    @Override
    public String toString() {
        return "Card{" +
                "title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", dueDate=" + dueDate +
                '}';
    }
}

class ListProject {
    private String name;
    private List<Card> cards = new ArrayList<>();

    public ListProject(String name) {
        this.name = name;
    }

    // CRUD de cartões
    public void addCard(Card card) { cards.add(card); }
    public List<Card> getCards() { return cards; }
    public void updateCard(int index, Card card) { cards.set(index, card); }
    public void removeCard(int index) { cards.remove(index); }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return "ListProject{" +
                "name='" + name + '\'' +
                ", cards=" + cards +
                '}';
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

    // CRUD de listas
    public void addList(ListProject list) { lists.add(list); }
    public List<ListProject> getLists() { return lists; }
    public void updateList(int index, ListProject list) { lists.set(index, list); }
    public void removeList(int index) { lists.remove(index); }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "Board{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", lists=" + lists +
                '}';
    }
}

class ProjectManager {
    private List<Board> boards = new ArrayList<>();

    // CRUD de quadros
    public void addBoard(Board board) { boards.add(board); }
    public List<Board> getBoards() { return boards; }
    public void updateBoard(int index, Board board) { boards.set(index, board); }
    public void removeBoard(int index) { boards.remove(index); }

    // Mover cartão entre listas
    public void moveCard(Board board, int fromListIndex, int cardIndex, int toListIndex) {
        Card card = board.getLists().get(fromListIndex).getCards().get(cardIndex);
        board.getLists().get(fromListIndex).removeCard(cardIndex);
        board.getLists().get(toListIndex).addCard(card);
    }
}

public class Main {
    public static void main(String[] args) {
        ProjectManager pm = new ProjectManager();

        // Criar quadro
        Board board = new Board("Projeto X", "Quadro do Projeto X");
        pm.addBoard(board);

        // Criar listas
        ListProject todo = new ListProject("To Do");
        ListProject doing = new ListProject("Doing");
        board.addList(todo);
        board.addList(doing);

        // Criar cartões
        Card card1 = new Card("Implementar login", "Criar tela de login", LocalDate.of(2026, 4, 10));
        todo.addCard(card1);

        // Visualizar
        System.out.println(pm.getBoards());

        // Mover cartão
        pm.moveCard(board, 0, 0, 1);

        // Visualizar após mover
        System.out.println(pm.getBoards());
    }
}
