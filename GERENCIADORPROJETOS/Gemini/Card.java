import java.time.LocalDate;

public class Card {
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
        return String.format("[%s] %s (Vence em: %s)", title, description, dueDate);
    }
}