import java.util.ArrayList;
import java.util.List;

public class Board {
    private String name;
    private String description;
    private List<TaskList> lists = new ArrayList<>();

    public Board(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }

    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }

    public List<TaskList> getLists() { return lists; }

    public void addList(TaskList list) {
        lists.add(list);
    }

    public void removeList(int index) {
        lists.remove(index);
    }

    @Override
    public String toString() {
        return "Quadro: " + name + " | " + description;
    }
}