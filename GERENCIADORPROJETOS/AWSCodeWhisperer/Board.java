import java.util.ArrayList;
import java.util.List;

public class Board {
    private static int counter = 1;
    private int id;
    private String name;
    private String description;
    private List<BoardList> lists = new ArrayList<>();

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
    public List<BoardList> getLists() { return lists; }

    @Override
    public String toString() {
        return "[" + id + "] " + name + " - " + description;
    }
}
