import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WordFinderTest {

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
