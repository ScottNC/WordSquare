import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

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

    public static int[] findLetterCount(String word) {
        int[] letterCount = new int[26];
        for (char c : word.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                letterCount[c - 'a']++;
            }
        }

        return letterCount;
    }

    public static boolean wordFits(int[] letterCount, String word) {
        for (char c : word.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                if (letterCount[c - 'a'] < 1)
                    return false;
                letterCount[c - 'a']--;
            }
        }
        return true;
    }
}
