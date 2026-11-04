public class Card {
    private static int counter = 1;
    private int id;
    private String title;
    private String description;
    private String dueDate;

    public Card(String title, String description, String dueDate) {
        this.id = counter++;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " | " + description + " | Vencimento: " + dueDate;
    }
}
