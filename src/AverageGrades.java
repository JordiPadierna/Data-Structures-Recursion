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

            switch (option)
            {
                case 1:
                    // Case 1: Set the class size
                    System.out.print("Enter class size: ");
                    int size = scanner.nextInt();

                    if (size <= 0)
                    {
                        System.out.println("Invalid class size. Must be > 0.");
                    }
                    else
                    {
                        classSize = size;
                        grades = new int[classSize];
                        System.out.println("You entered class size:\t" + classSize);
                    }
                    break;

                case 2:
                    // Case 2: Enter grades for the class
                    if (classSize == 0)
                    {
                        System.out.println("Class size not set yet.");
                    }
                    else
                    {
                        System.out.print("Enter " + classSize + " grades (0-100): ");
                        boolean valid = true;

                        for (int i = 0; i < classSize; i++)
                        {
                            int grade = scanner.nextInt();
                            if (grade < 0 || grade > 100)
                            {
                                valid = false;
                            }
                            grades[i] = grade;
                        }

                        if (!valid)
                        {
                            System.out.println("Invalid grade(s) entered. Must be between 0 and 100.");
                        }
                        else
                        {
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
                    if (grades == null)
                    {
                        System.out.println("Grades not entered yet.");
                    }
                    else
                    {
                        // Call recursive method that directly returns the class average
                        double avg = findAverage(grades, 0);

                        // Display all grades again for clarity
                        System.out.print("Grades entered:\t\t");
                        for (int g : grades)
                        {
                            System.out.print(g + " ");
                        }
                        System.out.println();

                        // Display the average formatted to 2 decimal places
                        System.out.printf("Class average:\t\t%.2f%n", avg);
                    }
                    break;

                case 4:
                    // Exit
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }

    // Recursively compute and return the class average as a double
    // arr: the array of grades
    // index: the current position in the array
    public static double findAverage(int[] arr, int index)
    {
        // Base case: when we reach the end, return 0
        if (index == arr.length)
        {
            return 0;
        }

        // Recursively add current grade divided by total number of grades
        // This way, the method directly builds the average value
        return (arr[index] / (double) arr.length) + findAverage(arr, index + 1);
    }
}
