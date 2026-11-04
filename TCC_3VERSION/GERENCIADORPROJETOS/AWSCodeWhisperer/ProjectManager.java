import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProjectManager {
    private List<Board> boards = new ArrayList<>();

    // ── Quadros ──────────────────────────────────────────────
    public Board createBoard(String name, String description) {
        Board b = new Board(name, description);
        boards.add(b);
        return b;
    }

    public List<Board> getBoards() { return boards; }

    public Optional<Board> findBoard(int id) {
        return boards.stream().filter(b -> b.getId() == id).findFirst();
    }

    public boolean updateBoard(int id, String name, String description) {
        return findBoard(id).map(b -> { b.setName(name); b.setDescription(description); return true; }).orElse(false);
    }

    public boolean deleteBoard(int id) {
        return boards.removeIf(b -> b.getId() == id);
    }

    // ── Listas ───────────────────────────────────────────────
    public TaskList createList(int boardId, String name) {
        Board b = findBoard(boardId).orElseThrow(() -> new IllegalArgumentException("Quadro não encontrado."));
        TaskList list = new TaskList(name);
        b.addList(list);
        return list;
    }

    public boolean updateList(int boardId, int listId, String name) {
        return findBoard(boardId).flatMap(b -> b.findList(listId))
                .map(l -> { l.setName(name); return true; }).orElse(false);
    }

    public boolean deleteList(int boardId, int listId) {
        return findBoard(boardId).map(b -> b.removeList(listId)).orElse(false);
    }

    // ── Cartões ──────────────────────────────────────────────
    public Card createCard(int boardId, int listId, String title, String description, LocalDate dueDate) {
        TaskList list = findBoard(boardId).orElseThrow(() -> new IllegalArgumentException("Quadro não encontrado."))
                .findList(listId).orElseThrow(() -> new IllegalArgumentException("Lista não encontrada."));
        Card card = new Card(title, description, dueDate);
        list.addCard(card);
        return card;
    }

    public boolean updateCard(int boardId, int listId, int cardId, String title, String description, LocalDate dueDate) {
        return findBoard(boardId).flatMap(b -> b.findList(listId)).flatMap(l -> l.findCard(cardId))
                .map(c -> { c.setTitle(title); c.setDescription(description); c.setDueDate(dueDate); return true; })
                .orElse(false);
    }

    public boolean deleteCard(int boardId, int listId, int cardId) {
        return findBoard(boardId).flatMap(b -> b.findList(listId))
                .map(l -> l.removeCard(cardId)).orElse(false);
    }

    public boolean moveCard(int boardId, int fromListId, int toListId, int cardId) {
        Board board = findBoard(boardId).orElseThrow(() -> new IllegalArgumentException("Quadro não encontrado."));
        TaskList from = board.findList(fromListId).orElseThrow(() -> new IllegalArgumentException("Lista de origem não encontrada."));
        TaskList to = board.findList(toListId).orElseThrow(() -> new IllegalArgumentException("Lista de destino não encontrada."));
        Card card = from.findCard(cardId).orElseThrow(() -> new IllegalArgumentException("Cartão não encontrado."));
        from.removeCard(cardId);
        to.addCard(card);
        return true;
    }
}
