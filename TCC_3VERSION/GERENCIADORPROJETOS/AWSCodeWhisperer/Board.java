import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Board {
    private static int counter = 1;
    private int id;
    private String name;
    private String description;
    private List<TaskList> lists = new ArrayList<>();

    public Board(String name, String description) {
        this.id = counter++;
        this.name = name;
        this.description = description;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<TaskList> getLists() { return lists; }

    public void addList(TaskList list) { lists.add(list); }

    public boolean removeList(int listId) {
        return lists.removeIf(l -> l.getId() == listId);
    }

    public Optional<TaskList> findList(int listId) {
        return lists.stream().filter(l -> l.getId() == listId).findFirst();
    }

    @Override
    public String toString() {
        return String.format("[Quadro #%d] %s - %s (%d lista(s))", id, name, description, lists.size());
    }
}
