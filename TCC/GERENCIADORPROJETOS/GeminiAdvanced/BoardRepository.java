import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BoardRepository extends JpaRepository<Board, Long> {}

public interface CardRepository extends JpaRepository<Card, Long> {
    List<Card> findByCardListId(Long listId);
}