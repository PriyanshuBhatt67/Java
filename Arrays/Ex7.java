
package Arrays;
/*Create a Student Marks Management Program.

Requirements:
1. Create an integer array to store marks of 5 students.
2. Take marks from the user using Scanner.
3. Display student numbers and their respective marks using a normal for loop.
4. Display all marks again using an enhanced for loop.

One additional challenge: Try to prevent users from entering marks below 0 or above 100. You can use 
if-else and a loop to validate the input.
*/
import java.util.Scanner;

public class Ex7 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Creating an array for 5 students
        int[] marks = new int[5];

        // Taking user input with validation
        System.out.println("===== ENTER STUDENT MARKS =====");

        for (int i = 0; i < marks.length; i++) {

            System.out.print("Student " + (i + 1) + ": ");
            marks[i] = scanner.nextInt();

            // Validating marks
            while (marks[i] < 0 || marks[i] > 100) {

                System.out.println("Invalid marks! Enter between 0 and 100.");

                System.out.print("Student " + (i + 1) + ": ");
                marks[i] = scanner.nextInt();

            }
        }

        // Displaying marks using Normal For Loop
        System.out.println("\n===== STUDENT RESULTS =====");

        for (int i = 0; i < marks.length; i++) {

            System.out.println("Student " + (i + 1) + ": " + marks[i]);

        }

        // Displaying marks using Enhanced For Loop
        System.out.println("\n===== ALL MARKS =====");

        for (int nums : marks) {

            System.out.println(nums);

        }

        scanner.close();
    }
}
