package ca.bcit.comp2522.numbergame;

import java.util.Random;
import java.util.Scanner;

/**
 * NumberGuessingGame class provides an interactive number guessing game.
 *
 * @author Abdullah Munawar Set D
 * @version 1.0
 */
public final class NumberGuessingGame
{
    private static final int    MIN_INPUT_VALUE = 1;
    private static final int    MAX_INPUT_VALUE = 10;
    private static final String EXIT_CHAR       = "X";

    /**
     * Entry point for the Number Guessing Game.
     * @param args command line arguments
     */
    public static void main(final String[] args)
    {
        System.out.println("Welcome to the Number Guessing Game!");

        boolean endGame;
        endGame = false;

        while (!endGame)
        {
            endGame = chooseNewNumber();
        }
    }

    /**
     * Logic to handle the game loop.
     * @param computerNumber the number the user must guess
     */
    private static boolean playGame(final int computerNumber)
    {
        final String prompt = String.format(
                "Guess a number between %d and %d (or '%s' to quit):",
                MIN_INPUT_VALUE, MAX_INPUT_VALUE, EXIT_CHAR);

        final Scanner keyboardScanner;
        keyboardScanner = new Scanner(System.in);

        while (true)
        {
            String userInput;
            userInput = getInput(prompt, keyboardScanner);

            if (userInput.equalsIgnoreCase(EXIT_CHAR))
            {
                System.out.println("Game has ended. Goodbye!");
                return true;
            }

            int userNumber;
            userNumber = Integer.parseInt(userInput);

            if (userNumber == computerNumber)
            {
                System.out.println("CORRECT!");
                return false;
            }
            else if (userNumber < MIN_INPUT_VALUE ||
                    userNumber > MAX_INPUT_VALUE)
            {
                System.out.println("Number is out of range. Try again.");
            }
            else
            {
                System.out.println("WRONG! Try again.");
            }
        }
    }

    /**
     * Chooses a random number for every new round.
     */
    private static boolean chooseNewNumber()
    {
        final Random randomGenerator;
        final int computerNumber;

        randomGenerator = new Random();
        computerNumber = randomGenerator.nextInt(MIN_INPUT_VALUE, MAX_INPUT_VALUE + 1);

        return playGame(computerNumber);
    }

    /**
     * Gets and validates input from the keyboard.
     * @param prompt the message to display to the user
     * @return a validated String input
     */
    private static String getInput(final String prompt,
                                   final Scanner keyboardScanner)
    {
        final String scannedInput;

        System.out.println(prompt);

        scannedInput = keyboardScanner.nextLine().trim();

        validateInput(scannedInput);
        return scannedInput;
    }

    /**
     * Validates that input is not empty and is either the exit char or an integer.
     *
     * @param input the string to validate
     * @throws RuntimeException if input is invalid
     */
    private static void validateInput(final String input)
    {
        final Scanner stringScanner;

        if (input == null ||
                input.isBlank())
        {
            throw new RuntimeException("Input is empty");
        }

        stringScanner = new Scanner(input);

        if (!stringScanner.hasNextInt() &&
                !input.equalsIgnoreCase(EXIT_CHAR))
        {
            stringScanner.close();
            throw new RuntimeException("Input is invalid: " + input);
        }
        stringScanner.close();
    }
}
