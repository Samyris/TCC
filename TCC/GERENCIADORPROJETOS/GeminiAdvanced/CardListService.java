import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CardListService {
    private final CardListRepository listRepository;
    private final BoardRepository boardRepository;

    public CardListService(CardListRepository listRepository, BoardRepository boardRepository) {
        this.listRepository = listRepository;
        this.boardRepository = boardRepository;
    }

    public CardList createList(Long boardId, CardList cardList) {
        Board board = boardRepository.findById(boardId).orElseThrow(() -> new RuntimeException("Quadro não encontrado"));
        cardList.setBoard(board);
        return listRepository.save(cardList);
    }

    public List<CardList> getListsByBoard(Long boardId) {
        return listRepository.findByBoardId(boardId);
    }

    public CardList updateList(Long id, String newName) {
        CardList list = listRepository.findById(id).orElseThrow(() -> new RuntimeException("Lista não encontrada"));
        list.setName(newName);
        return listRepository.save(list);
    }

    public void deleteList(Long id) {
        listRepository.deleteById(id);
    }
}