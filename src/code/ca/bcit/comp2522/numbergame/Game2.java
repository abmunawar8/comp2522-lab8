package ca.bcit.comp2522.numbergame;

import java.util.Scanner;

/**
 * Game class.
 *
 * @author Everyone
 *
 * @version 0.1
 */
public class Game2
{
    private static final int    MIN_INPUT_VALUE = 1;
    private static final int    MAX_INPUT_VALUE = 5;
    private static final String EXIT_CHAR = "x";

    public static void main(final String[] args)
    {
        getInput("Guess a random number from 1-5, or 'X' to exit:");
    }

    private static String getInput(final String prompt)
    {
        final Scanner keyboardScanner;
        final String scannedInput;

        keyboardScanner = new Scanner(System.in);

        System.out.println(prompt);

        scannedInput = keyboardScanner.nextLine();

        validateInput(scannedInput);
        keyboardScanner.close();

        return scannedInput;
    }

    private static void validateInput(final String input)
    {
        final Scanner stringScanner;

        if(input == null ||
                input.isBlank())
        {
            throw new RuntimeException("Input is empty");
        }

        stringScanner = new Scanner(input);

        if (stringScanner.hasNextInt())
        {
            final int numberGuess;
            numberGuess = stringScanner.nextInt();

            if (numberGuess < MIN_INPUT_VALUE ||
                    numberGuess > MAX_INPUT_VALUE)
            {
                stringScanner.close();
                throw new RuntimeException("Number is out of range: " + numberGuess);
            }
        }
        else if (!input.equalsIgnoreCase(EXIT_CHAR))
        {
            stringScanner.close();
            throw new RuntimeException("Input is invalid: " + input);
        }
        stringScanner.close();
    }
}
