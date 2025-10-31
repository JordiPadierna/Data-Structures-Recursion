// Name:         Jordi Padierna
// Class:        CS 3305/Section W02 (85199)
// Term:         Fall 2025
// Instructor:   Maxwell Bradley
// Assignment:   2
// IDE Name:     IntelliJ IDEA

import java.util.Scanner;

public class Vowels
{
    // Stores the string entered by the user
    private static String inputString = "";

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int option = 0;   // keeps track of menu choice

        // Keep showing the menu until user exits
        while (option != 3)
        {
            // Displaying the menu
            System.out.println();
            System.out.println("---------MAIN MENU---------");
            System.out.println("1. Read input string");
            System.out.println("2. Compute number of vowels");
            System.out.println("3. Exit program");
            System.out.println();
            System.out.print("Enter option number: ");

            option = scanner.nextInt();
            scanner.nextLine(); // clear leftover newline
            System.out.println();

            // Handle the user's menu choice using a switch statement.
            // Each case corresponds to a menu option:
            // 1 -> read input string
            // 2 -> compute and display number of vowels
            // 3 -> exit the program
            // default -> handle invalid menu entries
            switch (option)
            {
                case 1:
                    // Let the user enter a string
                    System.out.print("Enter input string: ");
                    inputString = scanner.nextLine();
                    break;

                case 2:
                    // If no string yet, warn the user
                    if (inputString.isEmpty())
                    {
                        System.out.println("No string entered yet.");
                    }
                    else
                    {
                        // Count vowels using recursion
                        int vowelCount = countVowels(inputString, 0);

                        // Show results
                        System.out.println("You entered string:\t" + inputString);
                        System.out.println("Number of vowels:\t" + vowelCount);
                    }
                    break;

                case 3:
                    // Exit the program
                    System.out.println("Exiting program...");
                    break;

                default:
                    // Handle invalid menu choice
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }


      // Counts the number of vowels in a string using recursion
      // str: the string to check
      // index: the current character position
      // returns: total number of vowels

    public static int countVowels(String str, int index)
    {
        // Stop when we reach the end
        if (index == str.length())
        {
            return 0;
        }

        // Check if current character is a vowel
        char c = Character.toLowerCase(str.charAt(index));
        int count = (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') ? 1 : 0;

        // Move to the next character
        return count + countVowels(str, index + 1);
    }
}