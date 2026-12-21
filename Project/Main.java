class Main {
    public static void main(String[] args) {
        (new Main()).init();
    }
    void print(Object o){ System.out.println(o);}
    void printt(Object o){ System.out.print(o);}

    void init(){
        // Variables
        String originalMessage = "HELLO";
        String encryptedMessage = "";
        String decryptedMessage = "";

        int choice = 1;
        int shift = 3;

        // Display menu
        System.out.println("SECRET DECODER RING");
        System.out.println("1. Morse Code");
        System.out.println("2. Caesar Cipher");
        System.out.println("3. Combined Encryption");

        // Select algorithm
        System.out.println("Selected option: " + choice);

        if (choice == 1) {

            encryptedMessage = morseCode(originalMessage);
            decryptedMessage = decryptMorse(encryptedMessage);

        }
        else if (choice == 2) {

            encryptedMessage = caesarCipher(originalMessage, shift);
            decryptedMessage = caesarDecipher(encryptedMessage, shift);

        }
        else if (choice == 3) {

            String firstStep = caesarCipher(originalMessage, shift);

            encryptedMessage = morseCode(firstStep);

            decryptedMessage = caesarDecipher(
                decryptMorse(encryptedMessage), shift);

        }

        // Display results
        System.out.println("Original: " + originalMessage);
        System.out.println("Encrypted: " + encryptedMessage);
        System.out.println("Decrypted: " + decryptedMessage);

    }


    // Morse Encryption
    public static String morseCode(String message) {

        String encrypted = "";

        String[] morse = {
            ".-", "-...", "-.-.", "-..", ".",
            "..-.", "--.", "....", "..", ".---",
            "-.-", ".-..", "--", "-.", "---",
            ".--.", "--.-", ".-.", "...", "-",
            "..-", "...-", ".--", "-..-", "-.--", "--.."
        };

        for (int i = 0; i < message.length(); i++) {

            char letter = message.charAt(i);

            if (letter >= 'A' && letter <= 'Z') {

                int position = letter - 'A';

                encrypted = encrypted + morse[position] + " ";

            }
            else if (letter == ' ') {

                encrypted = encrypted + "/ ";

            }
        }

        return encrypted;
    }


    // Morse Decryption
    public static String decryptMorse(String message) {

        String decrypted = "";

        String[] morse = {
            ".-", "-...", "-.-.", "-..", ".",
            "..-.", "--.", "....", "..", ".---",
            "-.-", ".-..", "--", "-.", "---",
            ".--.", "--.-", ".-.", "...", "-",
            "..-", "...-", ".--", "-..-", "-.--", "--.."
        };

        String[] letters = {
            "A", "B", "C", "D", "E", "F",
            "G", "H", "I", "J", "K", "L",
            "M", "N", "O", "P", "Q", "R",
            "S", "T", "U", "V", "W", "X",
            "Y", "Z"
        };

        String[] codes = message.split(" ");

        for (int i = 0; i < codes.length; i++) {

            if (codes[i].equals("/")) {
                decrypted = decrypted + " ";
            }
            else {
                for (int j = 0; j < morse.length; j++) {

                    if (codes[i].equals(morse[j])) {
                        decrypted = decrypted + letters[j];
                    }
                }
            }
        }

        return decrypted;
    }


    // Caesar Encryption
    public static String caesarCipher(String message, int shift) {

        String encrypted = "";

        for (int i = 0; i < message.length(); i++) {

            char letter = message.charAt(i);

            if (letter >= 'A' && letter <= 'Z') {

                int position = letter - 'A';

                position = (position + shift) % 26;

                char newLetter = (char)(position + 'A');

                encrypted = encrypted + newLetter;

            }
            else {
                encrypted = encrypted + letter;
            }
        }

        return encrypted;
    }


    // Caesar Decryption
    public static String caesarDecipher(String message, int shift) {

        String decrypted = "";

        for (int i = 0; i < message.length(); i++) {

            char letter = message.charAt(i);

            if (letter >= 'A' && letter <= 'Z') {

                int position = letter - 'A';

                position = (position - shift + 26) % 26;

                char newLetter = (char)(position + 'A');

                decrypted = decrypted + newLetter;

            }
            else {
                decrypted = decrypted + letter;
            }
        }

        return decrypted;
    }

}
