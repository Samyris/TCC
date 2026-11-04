import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BoardService {
    private List<Board> boards = new ArrayList<>();

    public Board create(String name, String description) {
        Board b = new Board(name, description);
        boards.add(b);
        return b;
    }

    public List<Board> findAll() { return boards; }

    public Optional<Board> findById(int id) {
        return boards.stream().filter(b -> b.getId() == id).findFirst();
    }

    public boolean update(int id, String name, String description) {
        return findById(id).map(b -> {
            b.setName(name);
            b.setDescription(description);
            return true;
        }).orElse(false);
    }

    public boolean delete(int id) {
        return boards.removeIf(b -> b.getId() == id);
    }
}
