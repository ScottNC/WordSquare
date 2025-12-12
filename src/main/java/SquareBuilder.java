import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;
import java.util.List;

public class SquareBuilder {

    public static void main(String[] args) {
        // Check if the right number of arguments is provided
        if (args.length < 2) {
            System.out.println("Usage: java SquareBuilder -cp out <number> <message");
            return;
        }

        int number;
        try {
            number = Integer.parseInt(args[0]); // first argument is the number
        } catch (NumberFormatException e) {
            System.err.println("First argument must be an integer.");
            return;
        }

        if (number < 2) {
            System.err.println("Integer must be greater than or equal to 2");
        }

        String baseSquare = args[1]; // second argument is the string

        System.out.println("Number: " + number);
        System.out.println("Base Square: " + baseSquare);

        if (Math.pow(number, 2) != baseSquare.length()) {
            System.err.println("Second argument must have length of number squared");
            return;
        }

        System.out.println("String length is square of input number");

        List<String> englishDictionary = fetchWordList();

        WordGrid wordGrid = new WordGrid(number, baseSquare, englishDictionary);

        if (wordGrid.availableWords.isEmpty()) {
            System.err.println("No available words");
            return;
        }

        boolean found = wordGrid.findSquare(0);

        if (!found) {
            System.err.println("No solution found");
            return;
        }

        System.out.println("Solution:\n");

        String square = wordGrid.printSquare(true);

        System.out.println(square);
    }

    private static List<String> fetchWordList() {
        String urlString = "http://norvig.com/ngrams/enable1.txt";

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlString))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            return Arrays.stream(response.body().split("\n")).toList();

        } catch (Exception e) {
            System.err.println("Error fetching dictionary: " + e.getMessage());
            e.printStackTrace();
            return List.of(); // return empty list on error
        }
    }
}
