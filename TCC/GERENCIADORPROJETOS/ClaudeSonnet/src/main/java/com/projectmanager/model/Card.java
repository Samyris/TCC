package com.projectmanager.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class Card {
    private final String id;
    private String title;
    private String description;
    private LocalDate dueDate;
    private CardStatus status;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public enum CardStatus {
        PENDENTE("Pendente"),
        EM_ANDAMENTO("Em Andamento"),
        CONCLUIDO("Concluído");

        private final String label;
        CardStatus(String label) { this.label = label; }
        public String getLabel() { return label; }
    }

    public Card(String title, String description, LocalDate dueDate) {
        this.id = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.status = CardStatus.PENDENTE;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDate getDueDate() { return dueDate; }
    public CardStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public void setTitle(String title) {
        this.title = title;
        this.updatedAt = LocalDateTime.now();
    }

    public void setDescription(String description) {
        this.description = description;
        this.updatedAt = LocalDateTime.now();
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
        this.updatedAt = LocalDateTime.now();
    }

    public void setStatus(CardStatus status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }

    public String getFormattedDueDate() {
        if (dueDate == null) return "Sem prazo";
        return dueDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    public String getFormattedUpdatedAt() {
        return updatedAt.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public boolean isOverdue() {
        return dueDate != null && dueDate.isBefore(LocalDate.now()) && status != CardStatus.CONCLUIDO;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s", id, title);
    }
}
