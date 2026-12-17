import java.util.Scanner;

public class PFASecretCipher {

    Scanner input = new Scanner(System.in);

    int[] shifts = {1, 2, 3, 4, 5};

    String encode(String message) {

        String coded = "";
        int count = 0;

        for (int i = 0; i < message.length(); i++) {

            char letter = message.charAt(i);

            if (letter >= 'A' && letter <= 'Z') {

                int shift = shifts[count % 5];

                letter = (char) ('A' +
                (letter - 'A' + shift) % 26);

                coded += substitute(letter);
                count++;

            } else if (letter >= 'a' && letter <= 'z') {

                int shift = shifts[count % 5];

                letter = (char) ('a' +
                (letter - 'a' + shift) % 26);

                coded += substitute(letter);
                count++;

            } else {
                coded += letter;
            }

            if (count > 0 && count % 3 == 0
                && i < message.length() - 1
                && Character.isLetter(message.charAt(i))) {

                coded += "~";
            }
        }

        return coded;
    }

  
    String decode(String message) {

        String decoded = "";
        int count = 0;

        for (int i = 0; i < message.length(); i++) {

            char letter = message.charAt(i);

            if (letter == '~') {
                continue;
            }

            boolean uppercase = Character.isUpperCase(letter);

            if (Character.isLetter(letter)) {

                letter = reverseSubstitute(letter);

                int shift = shifts[count % 5];

                if (uppercase) {
                    letter = (char) ('A' +
                    (letter - 'A' - shift + 26) % 26);
                } else {
                    letter = (char) ('a' +
                    (letter - 'a' - shift + 26) % 26);
                }

                decoded += letter;
                count++;

            } else {
                decoded += letter;
            }
        }

        return decoded;
    }


    String substitute(char letter) {

        if (letter == 'A' || letter == 'a') {
            return "@";
        } else if (letter == 'E' || letter == 'e') {
            return "3";
        } else if (letter == 'I' || letter == 'i') {
            return "!";
        } else if (letter == 'O' || letter == 'o') {
            return "0";
        } else if (letter == 'S' || letter == 's') {
            return "$";
        }

        return "" + letter;
    }

    
    char reverseSubstitute(char letter) {

        if (letter == '@') {
            return 'A';
        } else if (letter == '3') {
            return 'E';
        } else if (letter == '!') {
            return 'I';
        } else if (letter == '0') {
            return 'O';
        } else if (letter == '$') {
            return 'S';
        }

        return letter;
    }

    // MENU
    void menu() {

        String choice = "";

        while (!choice.equals("3")) {

            System.out.println("\n========================");
            System.out.println("    P.F.A. SECRET CIPHER");
            System.out.println("========================");
            System.out.println("1. Encode Message");
            System.out.println("2. Decode Message");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            choice = input.nextLine();

            if (choice.equals("1")) {

                System.out.print("Enter message: ");
                String message = input.nextLine();

                System.out.println("Encoded message:");
                System.out.println(encode(message));

            } else if (choice.equals("2")) {

                System.out.print("Enter secret code: ");
                String message = input.nextLine();

                System.out.println("Decoded message:");
                System.out.println(decode(message));

            } else if (choice.equals("3")) {

                System.out.println("Thank you for using P.F.A.!");

            } else {

                System.out.println("Invalid choice. Try again.");
            }
        }
    }

}
