package model;

import java.util.ArrayList;
import java.util.List;

public class TaskList {
    private int id;
    private String name;
    private List<Card> cards;

    public TaskList(int id, String name) {
        this.id = id;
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

    @Override
    public String toString() {
        return String.format("[ID: %d] %s (%d cartão(ões))", id, name, cards.size());
    }
}
