package com.projectmanager.repository;

import com.projectmanager.model.Board;
import com.projectmanager.model.BoardList;
import com.projectmanager.model.Card;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProjectRepository {
    private static ProjectRepository instance;
    private final List<Board> boards;

    private ProjectRepository() {
        this.boards = new ArrayList<>();
    }

    public static ProjectRepository getInstance() {
        if (instance == null) {
            instance = new ProjectRepository();
        }
        return instance;
    }

    // === BOARDS ===
    public void saveBoard(Board board) {
        boards.add(board);
    }

    public List<Board> findAllBoards() {
        return new ArrayList<>(boards);
    }

    public Optional<Board> findBoardById(String id) {
        return boards.stream()
                .filter(b -> b.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    public void deleteBoard(Board board) {
        boards.remove(board);
    }

    // === LISTS ===
    public Optional<BoardList> findListById(String boardId, String listId) {
        return findBoardById(boardId)
                .flatMap(board -> board.getLists().stream()
                        .filter(l -> l.getId().equalsIgnoreCase(listId))
                        .findFirst());
    }

    public Optional<BoardList> findListByIdGlobal(String listId) {
        return boards.stream()
                .flatMap(b -> b.getLists().stream())
                .filter(l -> l.getId().equalsIgnoreCase(listId))
                .findFirst();
    }

    // === CARDS ===
    public Optional<Card> findCardById(String listId, String cardId) {
        return findListByIdGlobal(listId)
                .flatMap(list -> list.getCards().stream()
                        .filter(c -> c.getId().equalsIgnoreCase(cardId))
                        .findFirst());
    }

    public Optional<Card> findCardByIdGlobal(String cardId) {
        return boards.stream()
                .flatMap(b -> b.getLists().stream())
                .flatMap(l -> l.getCards().stream())
                .filter(c -> c.getId().equalsIgnoreCase(cardId))
                .findFirst();
    }

    public Optional<BoardList> findListContainingCard(String cardId) {
        return boards.stream()
                .flatMap(b -> b.getLists().stream())
                .filter(l -> l.getCards().stream().anyMatch(c -> c.getId().equalsIgnoreCase(cardId)))
                .findFirst();
    }
}
