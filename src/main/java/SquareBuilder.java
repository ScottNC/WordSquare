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

        String baseSquare = args[1]; // second argument is the string

        System.out.println("Number: " + number);
        System.out.println("Base Square: " + baseSquare);

        if (Math.pow(number, 2) != baseSquare.length()) {
            System.err.println("Second argument must have length of number squared");
            return;
        }

        System.out.println("String length is square of input number");
    }
}
