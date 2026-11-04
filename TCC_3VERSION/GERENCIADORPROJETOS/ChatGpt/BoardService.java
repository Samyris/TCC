import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BoardService {
    private List<Board> boards = new ArrayList<>();

    public List<Board> getBoards() {
        return boards;
    }

    // BOARD
    public void createBoard(String name, String desc) {
        boards.add(new Board(name, desc));
    }

    public void deleteBoard(int index) {
        boards.remove(index);
    }

    // LIST
    public void createList(Board board, String name) {
        board.addList(new TaskList(name));
    }

    public void deleteList(Board board, int index) {
        board.removeList(index);
    }

    // CARD
    public void createCard(TaskList list, String title, String desc, LocalDate date) {
        list.addCard(new Card(title, desc, date));
    }

    public void deleteCard(TaskList list, int index) {
        list.removeCard(index);
    }

    public void moveCard(TaskList from, TaskList to, int cardIndex) {
        Card card = from.getCards().remove(cardIndex);
        to.addCard(card);
    }
}