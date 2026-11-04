import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Card {
    private static int nextId = 1;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private int id;
    private String title;
    private String description;
    private LocalDate dueDate;

    public Card(String title, String description, String dueDateStr) {
        this.id = nextId++;
        this.title = title;
        this.description = description;
        this.dueDate = parseDate(dueDateStr);
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDate getDueDate() { return dueDate; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setDueDate(String dueDateStr) { this.dueDate = parseDate(dueDateStr); }

    public static LocalDate parseDate(String dueDateStr) {
        if (dueDateStr == null || dueDateStr.trim().isEmpty()) return null;
        try {
            return LocalDate.parse(dueDateStr.trim(), FORMATTER);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public String getDueDateFormatted() {
        if (dueDate == null) return "Sem vencimento";
        String formatted = dueDate.format(FORMATTER);
        LocalDate today = LocalDate.now();
        if (dueDate.isBefore(today)) return formatted + " ⚠ VENCIDO";
        if (dueDate.isEqual(today)) return formatted + " ★ HOJE";
        return formatted;
    }

    public void displayCompact() {
        System.out.printf("  ║  [%d] %-29s║%n", id, truncate(title, 29));
        System.out.printf("  ║       Vence: %-21s║%n", getDueDateFormatted());
    }

    public void displayFull() {
        System.out.println("  ┌─────────────────────────────────────┐");
        System.out.printf("  │ Cartão [%d]%-27s│%n", id, "");
        System.out.println("  ├─────────────────────────────────────┤");
        System.out.printf("  │ Título: %-29s│%n", truncate(title, 29));
        System.out.printf("  │ Vence:  %-29s│%n", getDueDateFormatted());
        System.out.println("  ├─────────────────────────────────────┤");
        System.out.printf("  │ Descrição:%-27s│%n", "");
        // Wrap description
        if (description != null && !description.isEmpty()) {
            wrapAndPrint(description, 37);
        } else {
            System.out.printf("  │  (sem descrição)%-21s│%n", "");
        }
        System.out.println("  └─────────────────────────────────────┘");
    }

    private void wrapAndPrint(String text, int width) {
        String[] words = text.split(" ");
        StringBuilder line = new StringBuilder();
        for (String word : words) {
            if (line.length() + word.length() + 1 > width) {
                System.out.printf("  │  %-35s│%n", line.toString());
                line = new StringBuilder(word);
            } else {
                if (line.length() > 0) line.append(" ");
                line.append(word);
            }
        }
        if (line.length() > 0) System.out.printf("  │  %-35s│%n", line.toString());
    }

    private String truncate(String s, int max) {
        if (s == null) return "";
        return s.length() > max ? s.substring(0, max - 3) + "..." : s;
    }
}
