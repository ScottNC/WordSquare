import java.util.Arrays;
import java.util.List;

public class WordGrid {
    int n;
    int[] letterMap;
    List<String> availableWords;
    List<Integer> finalResult;


    public WordGrid (int n, String baseSquare, List<String> englishDictionary) {
        this.n = n;
        this.letterMap = WordFinder.findLetterCount(baseSquare);

        this.availableWords = englishDictionary.stream()
                .map(String::toLowerCase)
                .map(s -> s.replaceAll("[^a-z]", ""))
                .filter(s -> s.length() == n)
                .filter(s -> WordFinder.wordFits(this.letterMap, s))
                .toList();

        this.finalResult = Arrays.asList(new Integer[n]);
    }
}
