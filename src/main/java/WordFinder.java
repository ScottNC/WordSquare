import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class WordFinder {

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
        int[] newCount = Arrays.copyOf(letterCount, letterCount.length);

        for (char c : word.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                if (newCount[c - 'a'] < 1)
                    return false;
                newCount[c - 'a']--;
            }
        }
        return true;
    }
}
