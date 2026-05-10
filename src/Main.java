import java.util.*;

public class Main{
    static final int WORD_LENGTH = 5;
    static final int NUM_GUESSES = 6;

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> words = WordApi.getWords();

        if (words.size() == 0) {
            System.out.println("No words loaded. Please check your internet connection.");
            return;
        }

        String answer = getRandomWord(words);
    }

    public static String getRandomWord(ArrayList<String> words) {
        Random random = new Random();
        return words.get(random.nextInt(words.size()));
    }
}