package repository;

public class IdGenerator {
    private static int listId = 1;
    private static int cardId = 1;

    public static int nextListId() { return listId++; }
    public static int nextCardId() { return cardId++; }
}
