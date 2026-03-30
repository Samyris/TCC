package model;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private int id;
    private String name;
    private String description;
    private List<TaskList> lists;

    public Board(int id, String name, String description) {
        this.id = id;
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

    @Override
    public String toString() {
        return String.format("[ID: %d] %s - %s (%d lista(s))",
                id, name, description.isEmpty() ? "sem descrição" : description, lists.size());
    }
}
