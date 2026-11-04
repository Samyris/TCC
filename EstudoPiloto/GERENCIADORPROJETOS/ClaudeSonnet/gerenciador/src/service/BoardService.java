package service;

import model.Board;
import model.Card;
import model.TaskList;
import repository.BoardRepository;
import repository.IdGenerator;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class BoardService {
    private final BoardRepository repo;

    public BoardService(BoardRepository repo) {
        this.repo = repo;
    }

    // ── QUADROS ──────────────────────────────────────────

    public Board createBoard(String name, String description) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Nome do quadro não pode ser vazio.");
        return repo.save(name.trim(), description == null ? "" : description.trim());
    }

    public List<Board> listBoards() {
        return repo.findAll();
    }

    public Board getBoard(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Quadro com ID " + id + " não encontrado."));
    }

    public void updateBoard(int id, String name, String description) {
        Board board = getBoard(id);
        if (name != null && !name.isBlank()) board.setName(name.trim());
        if (description != null) board.setDescription(description.trim());
    }

    public void deleteBoard(int id) {
        if (!repo.delete(id)) throw new IllegalArgumentException("Quadro com ID " + id + " não encontrado.");
    }

    // ── LISTAS ────────────────────────────────────────────

    public TaskList createList(int boardId, String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Nome da lista não pode ser vazio.");
        Board board = getBoard(boardId);
        TaskList list = new TaskList(IdGenerator.nextListId(), name.trim());
        board.addList(list);
        return list;
    }

    public List<TaskList> listTaskLists(int boardId) {
        return getBoard(boardId).getLists();
    }

    public TaskList getList(int boardId, int listId) {
        Board board = getBoard(boardId);
        TaskList list = board.findListById(listId);
        if (list == null) throw new IllegalArgumentException("Lista com ID " + listId + " não encontrada no quadro.");
        return list;
    }

    public void updateList(int boardId, int listId, String name) {
        TaskList list = getList(boardId, listId);
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Nome da lista não pode ser vazio.");
        list.setName(name.trim());
    }

    public void deleteList(int boardId, int listId) {
        Board board = getBoard(boardId);
        if (!board.removeList(listId))
            throw new IllegalArgumentException("Lista com ID " + listId + " não encontrada no quadro.");
    }

    // ── CARTÕES ───────────────────────────────────────────

    public Card createCard(int boardId, int listId, String title, String description, LocalDate dueDate) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Título do cartão não pode ser vazio.");
        TaskList list = getList(boardId, listId);
        Card card = new Card(IdGenerator.nextCardId(), title.trim(),
                description == null ? "" : description.trim(), dueDate);
        list.addCard(card);
        return card;
    }

    public List<Card> listCards(int boardId, int listId) {
        return getList(boardId, listId).getCards();
    }

    public Card getCard(int boardId, int listId, int cardId) {
        TaskList list = getList(boardId, listId);
        Card card = list.findCardById(cardId);
        if (card == null) throw new IllegalArgumentException("Cartão com ID " + cardId + " não encontrado na lista.");
        return card;
    }

    public void updateCard(int boardId, int listId, int cardId,
                           String title, String description, LocalDate dueDate) {
        Card card = getCard(boardId, listId, cardId);
        if (title != null && !title.isBlank()) card.setTitle(title.trim());
        if (description != null) card.setDescription(description.trim());
        card.setDueDate(dueDate);
    }

    public void deleteCard(int boardId, int listId, int cardId) {
        TaskList list = getList(boardId, listId);
        if (!list.removeCard(cardId))
            throw new IllegalArgumentException("Cartão com ID " + cardId + " não encontrado na lista.");
    }

    public void moveCard(int boardId, int fromListId, int cardId, int toListId) {
        Board board = getBoard(boardId);
        TaskList fromList = getList(boardId, fromListId);
        TaskList toList   = getList(boardId, toListId);
        Card card = fromList.findCardById(cardId);
        if (card == null) throw new IllegalArgumentException("Cartão com ID " + cardId + " não encontrado.");
        fromList.removeCard(cardId);
        toList.addCard(card);
    }
}
