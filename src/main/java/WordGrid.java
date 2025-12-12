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

    public boolean findSquare(int order) {

        if (order >= n) {
            return true;
        }

        for (int i = 0; i < this.availableWords.size(); i++) {
            String word = this.availableWords.get(i);

            if (order > 0) {
                boolean match = true;
                for (int j = 0; j < order; j++) {
                    String checkWord = this.getWord(j);
                    assert checkWord != null;
                    if (word.charAt(j) != checkWord.charAt(order)) {
                        match = false;
                        break;
                    }
                }
                if (!match) {
                    continue;
                }
            }

            this.finalResult.set(order, i);

            if (this.findSquare(order + 1)) {
                return true;
            }
        }

        return false;
    }

    public String printSquare() {
        StringBuilder square = new StringBuilder();

        for (int i = 0; i < this.n; i++) {
            if (i > 0) {
                square.append('\n');
            }

            String addWord = this.getWord(i);

            if (addWord == null) {
                return null;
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
