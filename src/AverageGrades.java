// Name:         Jordi Padierna
// Class:        CS 3305/Section W02 (85199)
// Term:         Fall 2025
// Instructor:   Maxwell Bradley
// Assignment:   2
// IDE Name:     IntelliJ IDEA

import java.util.Scanner;

public class AverageGrades
{
    // Stores class size entered by the user
    private static int classSize = 0;
    // Array to hold student grades
    private static int[] grades = null;

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int option = 0;   // keeps track of menu choice

        // Keep showing the menu until user exits
        while (option != 4)
        {
            // Display the menu
            System.out.println();
            System.out.println("--------MAIN MENU-------");
            System.out.println("1. Read class size");
            System.out.println("2. Read class grades");
            System.out.println("3. Compute class average");
            System.out.println("4. Exit program");
            System.out.println();
            System.out.print("Enter option number: ");

            option = scanner.nextInt();

            // Handle the user's menu choice using a switch statement.
            // Each case corresponds to a menu option:
            // 1 -> read and set the class size
            // 2 -> read grades for all students
            // 3 -> compute and display class average
            // 4 -> exit the program
            // default -> handle invalid menu entries
            switch (option)
            {
                case 1:
                    // Case 1: Set the class size
                    // Prompt the user to enter the number of students in the class
                    System.out.print("Enter class size: ");
                    int size = scanner.nextInt();

                    // Check if the entered size is valid (greater than 0)
                    if (size <= 0)
                    {
                        System.out.println("Invalid class size. Must be > 0.");
                    }
                    else
                    {
                        // Store the valid class size and create the grades array
                        classSize = size;
                        grades = new int[classSize];

                        // Confirm to the user what they entered
                        System.out.println("You entered class size:\t" + classSize);
                    }
                    break;

                case 2:
                    // Case 2: Enter grades for the class
                    // First, check if the class size has been set
                    if (classSize == 0)
                    {
                        System.out.println("Class size not set yet.");
                    }
                    else
                    {
                        // Prompt the user to enter grades for all students
                        System.out.print("Enter " + classSize + " grades (0-100): ");
                        boolean valid = true; // flag to track if all grades are valid

                        // Loop through each student and read their grade
                        for (int i = 0; i < classSize; i++)
                        {
                            int grade = scanner.nextInt();

                            // Check if the grade is valid (0 to 100)
                            if (grade < 0 || grade > 100)
                            {
                                valid = false; // mark as invalid if out of range
                            }

                            // Store the grade in the array
                            grades[i] = grade;
                        }

                        // If any grade was invalid, show an error message
                        if (!valid)
                        {
                            System.out.println("Invalid grade(s) entered. Must be between 0 and 100.");
                        }
                        else
                        {
                            // Otherwise, print all the grades entered for confirmation
                            System.out.print("You entered grades:\t");
                            for (int g : grades)
                            {
                                System.out.print(g + " ");
                            }
                            System.out.println();
                        }
                    }
                    break;

                case 3:
                    // Case 3: Compute class average
                    // Check if grades have been entered
                    if (grades == null)
                    {
                        System.out.println("Grades not entered yet.");
                    }
                    else
                    {
                        // Call the recursive method to get sum, then divide by class size
                        double avg = findAverage(grades, 0) / (double) classSize;

                        // Display the average formatted to 2 decimal places
                        System.out.printf("Class average:\t\t%.2f%n", avg);
                    }
                    break;

                case 4:
                    // Case 4: Exit the program
                    System.out.println("Exiting program...");
                    break;

                default:
                    // Default case: Handle invalid menu option
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }


     // Finds the sum of all grades using recursion
     // arr: the array of grades
     // index: the current position in the array
     // returns: total sum of grades

    public static int findAverage(int[] arr, int index)
    {
        // Stop when we reach the end
        if (index == arr.length)
        {
            return 0;
        }
        // Add current grade and move to the next one
        return arr[index] + findAverage(arr, index + 1);
    }
}