import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class WordFinderTest {

    @Test
    public void testFilterByLength() {
        List<String> animals = List.of("aardvark", "barracuda", "cat", "dog", "elephant");
        List<String> result = WordFinder.filterByLength(animals, 3);

        assertEquals(List.of("cat", "dog"), result);
    }

    @Test
    public void testFilterByLength_NoWords() {
        List<String> animals = List.of("aardvark", "barracuda", "crocodile", "dinosaur", "elephant");
        List<String> result = WordFinder.filterByLength(animals, 3);

        assertEquals(List.of(), result);
    }

    @Test
    public void testFilterByLength_LongList() {
        List<String> animals = List.of(
                "elephant", "giraffe", "kangaroo", "lion", "octopus",
                "penguin", "hedgehog", "raccoon", "tiger", "walrus",
                "zebra", "hippo", "cheetah", "iguana", "falcon",
                "dolphin", "moose", "narwhal", "puma"
        );
        List<String> result = WordFinder.filterByLength(animals, 8);

        assertEquals(List.of("elephant", "kangaroo", "hedgehog"), result);
    }

}
