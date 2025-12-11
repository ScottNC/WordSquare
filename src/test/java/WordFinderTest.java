import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class WordFinderTest {

    @Test
    public void testFilterByLength() {
        List<String> animals = List.of("apple", "banana", "cat", "dog", "elephant");
        List<String> result = WordFinder.filterByLength(animals, 3);

        assertEquals(List.of("cat", "dog"), result);
    }

}
