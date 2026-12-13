import java.util.Scanner;

public class Main {

    // ==============================
    // 1) Email Analyzer
    // ==============================
    public static void analyzeEmail(String email) {
        int atIndex = email.indexOf('@');

        if (atIndex != -1) {
            String username = email.substring(0, atIndex);
            String domain = email.substring(atIndex);

            System.out.println("User Name is : " + username);
            System.out.println("Domain is : " + domain);
        } else {
            System.out.println("Invalid Email!");
        }
    }

    // ==============================
    // 2) Text Analyzer
    // ==============================
    public static void analyze_text(String text) {

        int upper = 0;
        int lower = 0;
        int digits = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (Character.isUpperCase(ch))
                upper++;
            else if (Character.isLowerCase(ch))
                lower++;
            else if (Character.isDigit(ch))
                digits++;
        }

        System.out.println("Uppercase letters: " + upper);
        System.out.println("Lowercase letters: " + lower);
        System.out.println("Digits: " + digits);
    }

    // ==============================
    // 3) Count Character
    // ==============================
    public static void countChar(String text, char target) {

        int count = 0;

        for (int i = 0; i < text.length(); i++) {

            if (text.charAt(i) == target)
                count++;
        }

        System.out.println("Character '" + target + "' repeated: " + count + " times");
    }

    // ==============================
    // 4) Encrypt Text (Replace vowels with *)
    // ==============================
    public static void encryptText(String text) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ) {
                result += "*";
            } else {
                result += ch;
            }
        }

        System.out.println("Encrypted Text: " + result);
    }

    // ==============================
    // 5) Spelling Challenge Game
    // ==============================
    public static void spellingGame() {

        Scanner input = new Scanner(System.in);
        String word = "UCAS";  // يمكنك تغيير الكلمة

        int correctCount = 0;
        int wrongAttempts = 0;

        System.out.println("Welcome to Spelling Challenge!");
        System.out.println("Write this word: " + word);

        for (int i = 1; i <= 5; i++) {

            System.out.print("Attempt " + i + ": ");
            String userInput = input.nextLine();

            if (userInput.equalsIgnoreCase(word)) {
                System.out.println("Correct!");
                correctCount++;
            } else {
                System.out.println("Wrong!");
                wrongAttempts++;

                // إذا أخطأ في المحاولة الأولى
                if (i == 1) {
                    System.out.println("Hint: " + word.charAt(0) + " - - " + word.charAt(word.length()-1));
                }

                // إذا أخطأ 3 مرات تنتهي الجولة
                if (wrongAttempts == 3) {
                    System.out.println("You lost the challenge!");
                    break;
                }
            }
        }

        System.out.println("Final Score: " + correctCount + " out of 5");

        if (correctCount == 5) {
            System.out.println("Excellent! أحسنت!");
        }

        // إعادة اللعبة
        System.out.print("Do you want to play again? (yes/no): ");
        String answer = input.nextLine();

        if (answer.equalsIgnoreCase("yes")) {
            spellingGame();
        } else {
            System.out.println("Goodbye!");
        }
    }

    // ==============================
    // Main Method
    // ==============================
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Question 1
        System.out.print("Enter Your Email: ");
        String email = input.nextLine();
        analyzeEmail(email);

        // Question 2
        System.out.print("\nEnter Text to Analyze: ");
        String text = input.nextLine();
        analyze_text(text);

        // Question 3
        System.out.print("\nEnter Text: ");
        String text2 = input.nextLine();
        System.out.print("Enter Character to Count: ");
        char ch = input.next().charAt(0);
        countChar(text2, ch);
        input.nextLine(); // تنظيف السطر

        // Question 4
        System.out.print("\nEnter Text to Encrypt: ");
        String text3 = input.nextLine();
        encryptText(text3);

        // Question 5
        spellingGame();
    }
}