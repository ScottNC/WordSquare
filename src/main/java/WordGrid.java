import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class WordGrid {
    // n is the length of the word square
    int n;

    // letterMap stores the frequencies of the 26 letters in the base square
    int[] letterMap;

    // availableWords is the subset of words from the dictionary that can form a valid word square
    List<String> availableWords;

    // finalResult holds the indices of the words selected for each row of the word square
    // Each index corresponds to a position in the availableWords list
    List<Integer> finalResult;

    Map<String, List<Integer>> prefixMap;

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

        Map<String, List<Integer>> prefixMap = new HashMap<>();
        for (int i = 0; i < this.availableWords.size(); i++) {
            String word = this.availableWords.get(i);

            // Shouldn't reach this
            if (word == null) {
                continue;
            }

            for (int j = 1; j <= n; j++) {
                prefixMap.computeIfAbsent(word.substring(0, j), k -> new ArrayList<>()).add(i);
            }
        }

        this.prefixMap = prefixMap;
    }

    // findSquare is a recursive function that is used to find the next word in a square
    // It iterates through every available word and checks in the first letters match teh previous words
    // It will return a boolean based on whether a solution is possible or not
    // If possible the solution will be saved in this.finalResult
    public boolean findSquare(int order) {

        // If the program reaches here it has a complete square
        if (order >= n) {
            return true;
        }

        List<Integer> possibleIndices = findPossibleWords(order);

        for (int i : possibleIndices) {
            String word = this.availableWords.get(i);

            // loops through every previous word in square to test of the characters prefix matches the column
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

            // Checks if square is made up of characters from initial input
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

    // printSquare converts the finalResult to the string the user wants to see
    // The final string isn't stored in the class it's generated here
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

    // getWords finds a word in a square based on the index
    private String getWord(int index) {
        Integer wordIndex = this.finalResult.get(index);
        if (wordIndex == null) {
            return null;
        }
        return this.availableWords.get(wordIndex);
    }

    private List<Integer> findPossibleWords(int order) {
        if (order > 0) {
            StringBuilder prefixBuilder = new StringBuilder();

            for (int j = 0; j < order; j++) {
                String checkWord = this.getWord(j);

                // Shouldn't reach this
                if (checkWord == null)
                    continue;

                prefixBuilder.append(checkWord.charAt(order));
            }

            String prefix = prefixBuilder.toString();

            return this.prefixMap.getOrDefault(prefix, List.of());
        } else {
            return IntStream.rangeClosed(0, this.availableWords.size() - 1)
                    .boxed()
                    .collect(Collectors.toList());
        }
    }
}
