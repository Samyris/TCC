package repository;

import model.Board;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BoardRepository {
    private final List<Board> boards = new ArrayList<>();
    private int nextId = 1;

    public Board save(String name, String description) {
        Board board = new Board(nextId++, name, description);
        boards.add(board);
        return board;
    }

    public List<Board> findAll() {
        return new ArrayList<>(boards);
    }

    public Optional<Board> findById(int id) {
        return boards.stream().filter(b -> b.getId() == id).findFirst();
    }

    public boolean delete(int id) {
        return boards.removeIf(b -> b.getId() == id);
    }

    public boolean exists(int id) {
        return boards.stream().anyMatch(b -> b.getId() == id);
    }
}
