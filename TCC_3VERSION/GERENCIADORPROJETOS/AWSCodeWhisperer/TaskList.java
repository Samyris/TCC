import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskList {
    private static int counter = 1;
    private int id;
    private String name;
    private List<Card> cards = new ArrayList<>();

    public TaskList(String name) {
        this.id = counter++;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Card> getCards() { return cards; }

    public void addCard(Card card) { cards.add(card); }

    public boolean removeCard(int cardId) {
        return cards.removeIf(c -> c.getId() == cardId);
    }

    public Optional<Card> findCard(int cardId) {
        return cards.stream().filter(c -> c.getId() == cardId).findFirst();
    }

    @Override
    public String toString() {
        return String.format(" [Lista #%d] %s (%d cartão(ões))", id, name, cards.size());
    }
}
