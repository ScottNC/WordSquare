import java.util.ArrayList;
import java.util.List;

public class WordFinder {
    public static List<String> filterByLength(List<String> words, int length) {
        List<String> wordOfLength = new ArrayList<>();

        for (String word : words) {
            if (word.length() == length) {
                wordOfLength.add(word);
            }
        }

        return wordOfLength;
    }
}
