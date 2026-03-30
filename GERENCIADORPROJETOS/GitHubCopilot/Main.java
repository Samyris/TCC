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
        return "Card{" + "title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", dueDate=" + dueDate + '}';
    }
}

class ProjectList {
    private String name;
    private List<Card> cards = new ArrayList<>();

    public ProjectList(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public void addCard(Card card) { cards.add(card); }
    public void removeCard(Card card) { cards.remove(card); }
    public List<Card> getCards() { return cards; }

    @Override
    public String toString() {
        return "List{" + "name='" + name + '\'' +
                ", cards=" + cards + '}';
    }
}

class Board {
    private String name;
    private String description;
    private List<ProjectList> lists = new ArrayList<>();

    public Board(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public void addList(ProjectList list) { lists.add(list); }
    public void removeList(ProjectList list) { lists.remove(list); }
    public List<ProjectList> getLists() { return lists; }

    @Override
    public String toString() {
        return "Board{" + "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", lists=" + lists + '}';
    }
}

class ProjectManager {
    private List<Board> boards = new ArrayList<>();

    public void createBoard(String name, String description) {
        boards.add(new Board(name, description));
    }

    public List<Board> getBoards() { return boards; }

    public void updateBoard(Board board, String newName, String newDescription) {
        board.setName(newName);
        board.setDescription(newDescription);
    }

    public void deleteBoard(Board board) { boards.remove(board); }

    public void moveCard(Board board, ProjectList fromList, ProjectList toList, Card card) {
        if (fromList.getCards().contains(card)) {
            fromList.removeCard(card);
            toList.addCard(card);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        ProjectManager pm = new ProjectManager();

        // Criar quadro
        pm.createBoard("Projeto X", "Quadro do Projeto X");
        Board board = pm.getBoards().get(0);

        // Criar listas
        ProjectList todo = new ProjectList("To Do");
        ProjectList doing = new ProjectList("Doing");
        board.addList(todo);
        board.addList(doing);

        // Criar cartões
        Card card1 = new Card("Implementar login", "Criar tela de login", LocalDate.of(2026, 4, 5));
        todo.addCard(card1);

        // Mover cartão
        pm.moveCard(board, todo, doing, card1);

        // Visualizar quadro
        System.out.println(board);
    }
}
