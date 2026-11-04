import java.util.List;
import java.util.Optional;

public class ListService {

    public BoardList create(Board board, String name) {
        BoardList list = new BoardList(name);
        board.getLists().add(list);
        return list;
    }

    public List<BoardList> findAll(Board board) { return board.getLists(); }

    public Optional<BoardList> findById(Board board, int id) {
        return board.getLists().stream().filter(l -> l.getId() == id).findFirst();
    }

    public boolean update(Board board, int id, String name) {
        return findById(board, id).map(l -> { l.setName(name); return true; }).orElse(false);
    }

    public boolean delete(Board board, int id) {
        return board.getLists().removeIf(l -> l.getId() == id);
    }
}
