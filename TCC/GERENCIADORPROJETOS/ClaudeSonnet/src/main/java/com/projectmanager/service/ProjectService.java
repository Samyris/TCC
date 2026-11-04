package com.projectmanager.service;

import com.projectmanager.model.Board;
import com.projectmanager.model.BoardList;
import com.projectmanager.model.Card;
import com.projectmanager.repository.ProjectRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class ProjectService {
    private final ProjectRepository repository;

    public ProjectService() {
        this.repository = ProjectRepository.getInstance();
    }

    // === BOARDS ===
    public Board createBoard(String name, String description) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do quadro não pode ser vazio.");
        }
        Board board = new Board(name.trim(), description != null ? description.trim() : "");
        repository.saveBoard(board);
        return board;
    }

    public List<Board> getAllBoards() {
        return repository.findAllBoards();
    }

    public Optional<Board> getBoardById(String id) {
        return repository.findBoardById(id);
    }

    public Board updateBoard(String id, String newName, String newDescription) {
        Board board = repository.findBoardById(id)
                .orElseThrow(() -> new IllegalArgumentException("Quadro não encontrado: " + id));
        if (newName != null && !newName.trim().isEmpty()) {
            board.setName(newName.trim());
        }
        if (newDescription != null) {
            board.setDescription(newDescription.trim());
        }
        return board;
    }

    public void deleteBoard(String id) {
        Board board = repository.findBoardById(id)
                .orElseThrow(() -> new IllegalArgumentException("Quadro não encontrado: " + id));
        repository.deleteBoard(board);
    }

    // === LISTS ===
    public BoardList createList(String boardId, String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da lista não pode ser vazio.");
        }
        Board board = repository.findBoardById(boardId)
                .orElseThrow(() -> new IllegalArgumentException("Quadro não encontrado: " + boardId));
        BoardList list = new BoardList(name.trim(), boardId);
        board.addList(list);
        return list;
    }

    public List<BoardList> getListsFromBoard(String boardId) {
        Board board = repository.findBoardById(boardId)
                .orElseThrow(() -> new IllegalArgumentException("Quadro não encontrado: " + boardId));
        return board.getLists();
    }

    public BoardList updateList(String boardId, String listId, String newName) {
        BoardList list = repository.findListById(boardId, listId)
                .orElseThrow(() -> new IllegalArgumentException("Lista não encontrada: " + listId));
        if (newName != null && !newName.trim().isEmpty()) {
            list.setName(newName.trim());
        }
        return list;
    }

    public void deleteList(String boardId, String listId) {
        Board board = repository.findBoardById(boardId)
                .orElseThrow(() -> new IllegalArgumentException("Quadro não encontrado: " + boardId));
        BoardList list = repository.findListById(boardId, listId)
                .orElseThrow(() -> new IllegalArgumentException("Lista não encontrada: " + listId));
        board.removeList(list);
    }

    // === CARDS ===
    public Card createCard(String boardId, String listId, String title, String description, LocalDate dueDate) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("O título do cartão não pode ser vazio.");
        }
        BoardList list = repository.findListById(boardId, listId)
                .orElseThrow(() -> new IllegalArgumentException("Lista não encontrada: " + listId));
        Card card = new Card(title.trim(), description != null ? description.trim() : "", dueDate);
        list.addCard(card);
        return card;
    }

    public List<Card> getCardsFromList(String boardId, String listId) {
        BoardList list = repository.findListById(boardId, listId)
                .orElseThrow(() -> new IllegalArgumentException("Lista não encontrada: " + listId));
        return list.getCards();
    }

    public Card updateCard(String listId, String cardId, String newTitle, String newDescription,
                           LocalDate newDueDate, Card.CardStatus newStatus) {
        Card card = repository.findCardById(listId, cardId)
                .orElseThrow(() -> new IllegalArgumentException("Cartão não encontrado: " + cardId));
        if (newTitle != null && !newTitle.trim().isEmpty()) {
            card.setTitle(newTitle.trim());
        }
        if (newDescription != null) {
            card.setDescription(newDescription.trim());
        }
        if (newDueDate != null) {
            card.setDueDate(newDueDate);
        }
        if (newStatus != null) {
            card.setStatus(newStatus);
        }
        return card;
    }

    public void deleteCard(String listId, String cardId) {
        BoardList list = repository.findListByIdGlobal(listId)
                .orElseThrow(() -> new IllegalArgumentException("Lista não encontrada: " + listId));
        Card card = repository.findCardById(listId, cardId)
                .orElseThrow(() -> new IllegalArgumentException("Cartão não encontrado: " + cardId));
        list.removeCard(card);
    }

    public void moveCard(String cardId, String targetListId, String boardId) {
        Card card = repository.findCardByIdGlobal(cardId)
                .orElseThrow(() -> new IllegalArgumentException("Cartão não encontrado: " + cardId));
        BoardList sourceList = repository.findListContainingCard(cardId)
                .orElseThrow(() -> new IllegalArgumentException("Lista origem não encontrada."));
        BoardList targetList = repository.findListById(boardId, targetListId)
                .orElseThrow(() -> new IllegalArgumentException("Lista destino não encontrada: " + targetListId));

        if (sourceList.getId().equals(targetList.getId())) {
            throw new IllegalArgumentException("O cartão já está nessa lista.");
        }
        if (!targetList.getBoardId().equals(sourceList.getBoardId())) {
            throw new IllegalArgumentException("Só é possível mover cartões dentro do mesmo quadro.");
        }

        sourceList.removeCard(card);
        targetList.addCard(card);
    }
}
