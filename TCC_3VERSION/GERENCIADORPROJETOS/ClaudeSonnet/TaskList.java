import java.util.ArrayList;
import java.util.List;

public class TaskList {
    private static int nextId = 1;
    private int id;
    private String name;
    private List<Card> cards;

    public TaskList(String name) {
        this.id = nextId++;
        this.name = name;
        this.cards = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public List<Card> getCards() { return cards; }

    public void setName(String name) { this.name = name; }

    public void addCard(Card card) { cards.add(card); }

    public boolean removeCard(int cardId) {
        return cards.removeIf(c -> c.getId() == cardId);
    }

    public Card findCardById(int cardId) {
        return cards.stream().filter(c -> c.getId() == cardId).findFirst().orElse(null);
    }

    public void display() {
        System.out.println("  ┌───────────────────────────────────┐");
        System.out.printf("  │ [%d] %-31s│%n", id, truncate(name, 31));
        System.out.printf("  │     Cartões: %-23s│%n", cards.size());
        System.out.println("  └───────────────────────────────────┘");
    }

    public void displayWithCards() {
        System.out.println("\n  ╔═══════════════════════════════════╗");
        System.out.printf("  ║ Lista [%d]: %-24s║%n", id, truncate(name, 24));
        System.out.println("  ╠═══════════════════════════════════╣");
        if (cards.isEmpty()) {
            System.out.println("  ║   (nenhum cartão nesta lista)     ║");
        } else {
            for (Card card : cards) {
                card.displayCompact();
            }
        }
        System.out.println("  ╚═══════════════════════════════════╝");
    }

    private String truncate(String s, int max) {
        if (s == null) return "";
        return s.length() > max ? s.substring(0, max - 3) + "..." : s;
    }
}
