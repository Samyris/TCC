import java.util.ArrayList;
import java.util.List;

public class Board {
    private static int nextId = 1;
    private int id;
    private String name;
    private String description;
    private List<TaskList> lists;

    public Board(String name, String description) {
        this.id = nextId++;
        this.name = name;
        this.description = description;
        this.lists = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public List<TaskList> getLists() { return lists; }

    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }

    public void addList(TaskList list) { lists.add(list); }

    public boolean removeList(int listId) {
        return lists.removeIf(l -> l.getId() == listId);
    }

    public TaskList findListById(int listId) {
        return lists.stream().filter(l -> l.getId() == listId).findFirst().orElse(null);
    }

    public void display() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.printf("│ [%d] %-37s│%n", id, truncate(name, 37));
        System.out.printf("│     %-37s│%n", truncate(description, 37));
        System.out.printf("│     Listas: %-29s│%n", lists.size());
        System.out.println("└─────────────────────────────────────────┘");
    }

    private String truncate(String s, int max) {
        if (s == null) return "";
        return s.length() > max ? s.substring(0, max - 3) + "..." : s;
    }
}
