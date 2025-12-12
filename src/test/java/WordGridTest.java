import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class WordGridTest {

    @Test
    public void testInit() {
        int n = 3;
        String baseSquare = "catdoghat";
        List<String> dictionary = List.of("cat", "dog", "that", "hat", "owl", "tag");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        assertEquals(wordGrid.availableWords, List.of("cat", "dog", "hat", "tag"));

        assertEquals(2, wordGrid.letterMap[0]); // Two As
        assertEquals(0, wordGrid.letterMap[1]); // No Bs
        assertEquals(1, wordGrid.letterMap[2]); // One C
        assertEquals(3, wordGrid.finalResult.size());

        assertEquals(List.of(0), wordGrid.prefixMap.getOrDefault("c", List.of()));
        assertEquals(List.of(3), wordGrid.prefixMap.getOrDefault("ta", List.of()));
    }

    @Test
    public void testInit_SimilarPrefixes() {
        int n = 3;
        String baseSquare = "catnutbin";
        List<String> dictionary = List.of("cat", "nun", "nut", "tin", "can", "nit");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        assertEquals(List.of(0, 4), wordGrid.prefixMap.getOrDefault("ca", List.of()));
        assertEquals(List.of(1, 2, 5), wordGrid.prefixMap.getOrDefault("n", List.of()));
        assertEquals(List.of(1, 2), wordGrid.prefixMap.getOrDefault("nu", List.of()));
    }

    @Test
    public void testInit_Capitals() {
        int n = 3;
        String baseSquare = "catdoghat";
        List<String> dictionary = List.of("CAT", "doG", "tHat", "hat", "owl", "TAg");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        assertEquals(wordGrid.availableWords, List.of("cat", "dog", "hat", "tag"));
        assertEquals(2, wordGrid.letterMap[0]); // Two As
        assertEquals(0, wordGrid.letterMap[1]); // No Bs
        assertEquals(1, wordGrid.letterMap[2]); // One C
    }

    @Test
    public void testInit_Characters() {
        int n = 3;
        String baseSquare = "catdoghat";
        List<String> dictionary = List.of("cat12", "dog++", "that", "ha t", "owl", " tag");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        assertEquals(wordGrid.availableWords, List.of("cat", "dog", "hat", "tag"));
    }

    @Test
    public void testInit_Empty() {
        int n = 3;
        String baseSquare = "bingo";
        List<String> dictionary = List.of("cat", "dog", "that", "hat", "owl", "tag");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        assertEquals(wordGrid.availableWords, List.of());
    }

    @Test
    public void testFindSquare_End() {
        int n = 3;
        String baseSquare = "abbccdeef";
        List<String> dictionary = List.of("abc", "bde", "cef");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        wordGrid.finalResult.set(0, 0);
        wordGrid.finalResult.set(1, 1);

        boolean found = wordGrid.findSquare(2);

        assertTrue(found);
        assertEquals(wordGrid.finalResult, List.of(0, 1, 2));
    }

    @Test
    public void testFindSquare_EndBiggerDictionary() {
        int n = 3;
        String baseSquare = "abbccdeef";
        List<String> dictionary = List.of("ace", "edb", "bde", "abc", "bba", "cef", "abf");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        wordGrid.finalResult.set(0, 3);
        wordGrid.finalResult.set(1, 2);

        boolean found = wordGrid.findSquare(2);

        assertTrue(found);
        assertEquals(wordGrid.finalResult, List.of(3, 2, 5));
    }

    @Test
    public void testFindSquare_NearEnd() {
        int n = 3;
        String baseSquare = "abbccdeef";
        List<String> dictionary = List.of("ace", "edb", "bde", "abc", "bba", "cef", "abf");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        wordGrid.finalResult.set(0, 3);

        boolean found = wordGrid.findSquare(1);

        assertTrue(found);
        assertEquals(wordGrid.finalResult, List.of(3, 2, 5));
    }

    @Test
    public void testFindSquare_Start() {
        int n = 3;
        String baseSquare = "abbccdeef";
        List<String> dictionary = List.of("ace", "edb", "bde", "abc", "bba", "cef", "abf");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        boolean found = wordGrid.findSquare(0);

        assertTrue(found);
        assertEquals(wordGrid.finalResult, List.of(3, 2, 5));
    }

    @Test
    public void testFindSquare_NoEnd() {
        int n = 3;
        String baseSquare = "abbccdeef";
        List<String> dictionary = List.of("ace", "edb", "bde", "abc", "bba", "abf");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        boolean found = wordGrid.findSquare(0);

        assertFalse(found);
    }

    @Test
    public void testFindSquare_Length4() {
        int n = 4;
        String baseSquare = "aaccdeeeemmnnnoo";
        List<String> dictionary = List.of("once", "cane", "coed", "acme", "dace", "moan", "none", "need", "nada");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        boolean found = wordGrid.findSquare(0);

        assertTrue(found);
        assertEquals(wordGrid.finalResult, List.of(5, 0, 3, 7));
    }

    @Test
    public void testFindSquare_Length5() {
        int n = 5;
        String baseSquare = "aaaeeeefhhmoonssrrrrttttw";
        List<String> dictionary = List.of("ashes", "stone", "armor", "arena", "feast", "earth", "amass", "threw");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        boolean found = wordGrid.findSquare(0);

        assertTrue(found);
        assertEquals(wordGrid.finalResult, List.of(4, 5, 2, 1, 7));
    }

    @Test
    public void testFindSquare_Length7() {
        int n = 7;
        String baseSquare = "aaaaaaaaabbeeeeeeedddddggmmlloooonnssssrrrruvvyyy";
        List<String> dictionary = List.of("bravado", "amoebas", "odyssey", "regular", "renamed", "degrade", "analogy", "valuers");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        boolean found = wordGrid.findSquare(0);

        assertTrue(found);
        assertEquals(wordGrid.finalResult, List.of(0, 4, 6, 7, 1, 5, 2));
    }

    @Test
    public void testFindSquare_NoMatch() {
        int n = 3;
        String baseSquare = "abbccdeef";
        List<String> dictionary = List.of("abb", "bcc", "bcd");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        boolean found = wordGrid.findSquare(0);

        assertFalse(found);
    }

    @Test
    public void testPrintSquare() {
        int n = 4;
        String baseSquare = "aaccdeeeemmnnnoo";
        List<String> dictionary = List.of("once", "cane", "coed", "acme", "dace", "moan", "none", "need", "nada");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        wordGrid.finalResult.set(0, 5);
        wordGrid.finalResult.set(1, 0);
        wordGrid.finalResult.set(2, 3);
        wordGrid.finalResult.set(3, 7);

        String square = wordGrid.printSquare(true);
        String expectedSquare = "moan\nonce\nacme\nneed";

        assertEquals(expectedSquare, square);
    }

    @Test
    public void testPrintSquare_UnfinishedSquare() {
        int n = 4;
        String baseSquare = "aaccdeeeemmnnnoo";
        List<String> dictionary = List.of("once", "cane", "coed", "acme", "dace", "moan", "none", "need", "nada");

        WordGrid wordGrid = new WordGrid(n, baseSquare, dictionary);

        String square = wordGrid.printSquare(true);

        // return null for non existent square
        assertNull(square);
    }
}
