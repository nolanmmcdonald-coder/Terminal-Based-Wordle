import java.util.*;

public class Main{
    static final int WORD_LENGTH = 5;
    static final int MAX_GUESSES = 6;

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> words = WordApi.getWords();

        if (words.size() == 0) {
            System.out.println("No words loaded. Please check your internet connection.");
            return;
        }

        String answer = getRandomWord(words);

        System.out.println("Welcome to Java Wordle!");
        System.out.println("Guess the 5-letter word. You have 6 tries.");
        System.out.println("G = correct letter & position");
        System.out.println("Y = correct letter & incorrect position");

        for (int attempt = 1; attempt <= MAX_GUESSES; attempt++) {
            System.out.print("Guess " + attempt + ": ");
            String guess = scanner.nextLine().toLowerCase();

            if (guess.length() != WORD_LENGTH) {
                System.out.println("Your guess must be exactly 5 letters.");
                attempt--;
                continue;
            }

            String feedback = getFeedback(guess, answer);
            System.out.println("Feedback: " + feedback);

            if (guess.equals(answer)) {
                System.out.println("You won! The word was: " + answer);
                return;
            }
        }

        System.out.println("You lost! The word was: " + answer);
    }

    public static String getRandomWord(ArrayList<String> words) {
        Random random = new Random();
        return words.get(random.nextInt(words.size()));
    }

    public static String getFeedback(String guess, String answer) {
        StringBuilder feedback = new StringBuilder();

        for (int i = 0; i < WORD_LENGTH; i++) {
            char guessChar = guess.charAt(i);

            if (guessChar == answer.charAt(i)) {
                feedback.append("G");
            } else if (answer.indexOf(guessChar) != -1) {
                feedback.append("Y");
            } else {
                feedback.append("_");
            }
        }

        return feedback.toString();
    }
}