package collectionProgram;

import java.util.Scanner;

public class TextAnimate {

    public static void main(String[] args) throws InterruptedException {
        // Initialize required variables
        char currentChar;
        String animatedText = "";

        // Create a scanner for user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for input
        System.out.print("Enter the text to animate: ");
        String inputText = scanner.nextLine();
        char[] characters = inputText.toCharArray();

        // Process each character for animation
        for (char targetChar : characters) {
            if (targetChar == ' ') {
                // If the character is a space, add it directly to the result
                animatedText += targetChar;
                System.out.println(animatedText);
            } else {
                // Animate the character transition
                for (currentChar = 'A'; currentChar <= targetChar; currentChar++) {
                    Thread.sleep(20); // Delay for animation effect
                    System.out.println(animatedText + currentChar);
                }
                animatedText += targetChar; // Append the final character to the result
                System.out.println(animatedText);
            }
        }

        // Close the scanner to release resources
        scanner.close();
    }
}