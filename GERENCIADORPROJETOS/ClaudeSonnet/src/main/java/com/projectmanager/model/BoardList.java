package com.projectmanager.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BoardList {
    private final String id;
    private String name;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private final List<Card> cards;
    private final String boardId;

    public BoardList(String name, String boardId) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.name = name;
        this.boardId = boardId;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.cards = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public List<Card> getCards() { return cards; }
    public String getBoardId() { return boardId; }

    public void setName(String name) {
        this.name = name;
        this.updatedAt = LocalDateTime.now();
    }

    public void addCard(Card card) {
        this.cards.add(card);
        this.updatedAt = LocalDateTime.now();
    }

    public void removeCard(Card card) {
        this.cards.remove(card);
        this.updatedAt = LocalDateTime.now();
    }

    public String getFormattedCreatedAt() {
        return createdAt.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%d cartão(ões))", id, name, cards.size());
    }
}
