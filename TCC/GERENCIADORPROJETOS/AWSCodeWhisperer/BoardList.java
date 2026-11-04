import java.util.ArrayList;
import java.util.List;

public class BoardList {
    private static int counter = 1;
    private int id;
    private String name;
    private List<Card> cards = new ArrayList<>();

    public BoardList(String name) {
        this.id = counter++;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Card> getCards() { return cards; }

    @Override
    public String toString() {
        return "[" + id + "] " + name;
    }
}
