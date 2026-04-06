import java.util.List;
import java.util.Optional;

public class CardService {

    public Card create(BoardList list, String title, String description, String dueDate) {
        Card card = new Card(title, description, dueDate);
        list.getCards().add(card);
        return card;
    }

    public List<Card> findAll(BoardList list) { return list.getCards(); }

    public Optional<Card> findById(BoardList list, int id) {
        return list.getCards().stream().filter(c -> c.getId() == id).findFirst();
    }

    public boolean update(BoardList list, int id, String title, String description, String dueDate) {
        return findById(list, id).map(c -> {
            c.setTitle(title);
            c.setDescription(description);
            c.setDueDate(dueDate);
            return true;
        }).orElse(false);
    }

    public boolean delete(BoardList list, int id) {
        return list.getCards().removeIf(c -> c.getId() == id);
    }

    public boolean move(Board board, int cardId, int fromListId, int toListId) {
        Optional<BoardList> from = board.getLists().stream().filter(l -> l.getId() == fromListId).findFirst();
        Optional<BoardList> to = board.getLists().stream().filter(l -> l.getId() == toListId).findFirst();
        if (from.isEmpty() || to.isEmpty()) return false;
        Optional<Card> card = findById(from.get(), cardId);
        if (card.isEmpty()) return false;
        from.get().getCards().remove(card.get());
        to.get().getCards().add(card.get());
        return true;
    }
}
