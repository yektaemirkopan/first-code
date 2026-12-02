import java.util.Locale;
import java.util.Scanner;

public class TextAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your text:");
        String text = sc.nextLine();

        String vowelLetters = "aeiou";
        int vowels = 0, consonants = 0, special = 0, digits = 0;

        String lower = text.toLowerCase(Locale.ENGLISH);

        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);

            if (Character.isLetter(c)) {
                if (vowelLetters.indexOf(c) >= 0) {
                    vowels++;
                } else {
                    consonants++;
                }
            } else if (Character.isDigit(c)) {
                digits++;
            } else if (!Character.isWhitespace(c)) {
                special++;
            }
        }

        System.out.println();
        System.out.println("Vowels             : " + vowels);
        System.out.println("Consonants         : " + consonants);
        System.out.println("Special characters : " + special);
        System.out.println("Digits             : " + digits);

        System.out.println();
        System.out.println("Press Enter to exit...");
        sc.nextLine();

        sc.close();
    }
}