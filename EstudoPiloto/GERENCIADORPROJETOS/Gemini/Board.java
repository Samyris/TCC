import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

// Entidade de menor nível: O Cartão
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
    public void setDescription(String description) { this.description = description; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    @Override
    public String toString() {
        return String.format("[%s] - %s (Vence em: %s)", title, description, dueDate);
    }
}

// Entidade intermediária: A Lista (ex: "A fazer", "Em andamento")
class ProjectList {
    private String name;
    private List<Card> cards;

    public ProjectList(String name) {
        this.name = name;
        this.cards = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Card> getCards() { return cards; }

    public void addCard(Card card) { cards.add(card); }
    public void removeCard(Card card) { cards.remove(card); }
}

// Entidade de topo: O Quadro
class Board {
    private String name;
    private String description;
    private List<ProjectList> lists;

    public Board(String name, String description) {
        this.name = name;
        this.description = description;
        this.lists = new ArrayList<>();
    }

    // Getters e Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public List<ProjectList> getLists() { return lists; }

    public void addList(ProjectList list) { lists.add(list); }

    // ESTE É O MÉTODO QUE ESTÁ FALTANDO:
    public String getDescription() {
        return description;
    }    
}