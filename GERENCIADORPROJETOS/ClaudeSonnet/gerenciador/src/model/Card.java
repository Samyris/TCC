package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Card {
    private int id;
    private String title;
    private String description;
    private LocalDate dueDate;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Card(int id, String title, String description, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDate getDueDate() { return dueDate; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public static LocalDate parseDate(String dateStr) throws DateTimeParseException {
        if (dateStr == null || dateStr.isBlank()) return null;
        return LocalDate.parse(dateStr.trim(), FORMATTER);
    }

    public String getFormattedDueDate() {
        if (dueDate == null) return "sem vencimento";
        String formatted = dueDate.format(FORMATTER);
        if (dueDate.isBefore(LocalDate.now())) return formatted + " ⚠ ATRASADO";
        if (dueDate.isEqual(LocalDate.now())) return formatted + " ⏰ HOJE";
        return formatted;
    }

    @Override
    public String toString() {
        return String.format("[ID: %d] %s | Vencimento: %s | %s",
                id, title, getFormattedDueDate(),
                description.isEmpty() ? "sem descrição" : description);
    }
}
