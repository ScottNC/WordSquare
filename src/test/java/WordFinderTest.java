import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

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

    @Test
    public void testLetterCount() {
        int[] letterCount = WordFinder.findLetterCount("banana");

        assertEquals(letterCount.length, 26);
        assertEquals(letterCount[0], 3);
        assertEquals(letterCount[1], 1);
        assertEquals(letterCount[13], 2);
    }

    @Test
    public void testWordFits() {
        int[] letterCount = WordFinder.findLetterCount("banana");

        assertFalse(WordFinder.wordFits(letterCount, "bat"));
        assertTrue(WordFinder.wordFits(letterCount, "naan"));
    }

}
