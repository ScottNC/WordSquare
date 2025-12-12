import java.util.Arrays;
import java.util.List;
import java.util.Objects;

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

    public boolean findSquare(int order) {

        if (order >= n) {
            return true;
        }

        for (int i = 0; i < this.availableWords.size(); i++) {
            String word = this.availableWords.get(i);

            boolean match = true;
            if (order > 0) {
                for (int j = 0; j < order; j++) {
                    String checkWord = this.getWord(j);
                    if (checkWord == null)
                        continue;

                    if (word.charAt(j) != checkWord.charAt(order)) {
                        match = false;
                        break;
                    }
                }
                if (!match) continue;
            }

            this.finalResult.set(order, i);

            String flattenedSquare = this.printSquare(false);
            if (!WordFinder.wordFits(this.letterMap, flattenedSquare)) {
                this.finalResult.set(order, null); // undo
                continue;
            }

            if (this.findSquare(order + 1)) {
                return true;
            }

            this.finalResult.set(order, null);
        }

        return false;
    }


    public String printSquare(boolean newLine) {
        StringBuilder square = new StringBuilder();

        for (int i = 0; i < this.n; i++) {
            if (i > 0 && newLine) {
                square.append('\n');
            }

            String addWord = this.getWord(i);

            if (addWord == null) {
                if (newLine)
                    return null;
                return square.toString();
            }
            square.append(this.getWord(i));
        }

        return square.toString();
    }

    private String getWord(int index) {
        Integer wordIndex = this.finalResult.get(index);
        if (wordIndex == null) {
            return null;
        }
        return this.availableWords.get(wordIndex);
    }
}
