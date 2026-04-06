import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class CardService {
    private final CardRepository cardRepository;
    private final CardListRepository listRepository;

    public CardService(CardRepository cardRepository, CardListRepository listRepository) {
        this.cardRepository = cardRepository;
        this.listRepository = listRepository;
    }

    public Card createCard(Long listId, Card card) {
        CardList list = listRepository.findById(listId).orElseThrow(() -> new RuntimeException("Lista não encontrada"));
        card.setCardList(list);
        return cardRepository.save(card);
    }

    public List<Card> getCardsByList(Long listId) {
        return cardRepository.findByCardListId(listId);
    }

    public Card updateCard(Long id, String newTitle, String newDescription, LocalDate newDueDate) {
        Card card = cardRepository.findById(id).orElseThrow(() -> new RuntimeException("Cartão não encontrado"));
        card.setTitle(newTitle);
        card.setDescription(newDescription);
        card.setDueDate(newDueDate);
        return cardRepository.save(card);
    }

    public void deleteCard(Long id) {
        cardRepository.deleteById(id);
    }

    // Regra de negócio: Mover cartão garantindo que as listas pertençam ao mesmo quadro
    public Card moveCard(Long cardId, Long newListId) {
        Card card = cardRepository.findById(cardId)
                .orElseThrow(() -> new RuntimeException("Cartão não encontrado"));
        CardList newList = listRepository.findById(newListId)
                .orElseThrow(() -> new RuntimeException("Nova lista não encontrada"));

        Long currentBoardId = card.getCardList().getBoard().getId();
        Long newBoardId = newList.getBoard().getId();

        if (!currentBoardId.equals(newBoardId)) {
            throw new IllegalArgumentException("Operação inválida: As listas pertencem a quadros diferentes.");
        }

        card.setCardList(newList);
        return cardRepository.save(card);
    }

    private static class CardList {

        public CardList() {
        }
    }
}