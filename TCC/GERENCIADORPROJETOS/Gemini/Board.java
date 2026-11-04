import java.util.ArrayList;
import java.util.List;

public class Board {
    private String name;
    private String description;
    private List<ProjectList> lists;

    public Board(String name, String description) {
        this.name = name;
        this.description = description;
        this.lists = new ArrayList<>();
    }

    // Getters e Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public List<ProjectList> getLists() { return lists; }

    public void addList(ProjectList list) { lists.add(list); }

    public void moveCard(int fromListIdx, int cardIdx, int toListIdx) {
        if (fromListIdx < lists.size() && toListIdx < lists.size()) {
            ProjectList source = lists.get(fromListIdx);
            ProjectList target = lists.get(toListIdx);
            
            if (cardIdx < source.getCards().size()) {
                Card card = source.getCards().remove(cardIdx);
                target.addCard(card);
            }
        }
    }
}