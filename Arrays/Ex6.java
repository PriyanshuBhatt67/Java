package Arrays;
/*Exercise 6 — Enhanced for loop
Easy

Create an array of 10 integers.

Take user input for all 10 elements.

Display all elements using an enhanced for loop.

Concepts: Enhanced for loop, Scanner


*/
import java.util.Scanner;
public class Ex6 {
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);// Taking User Input from keyboard
        // Creating An Array of 10 integers according to question
        int[] Array = new int[10];
        // Taking User Input
        for(int i=0;i<Array.length;i++)
        {
System.out.println(":Enter Element " + (i+1)  +  " : ");
Array[i] = scanner.nextInt();
        }
       
        // Displaying array elements using Normal For Loop
        System.out.println("\nStudent Marks:");

        for (int i = 0; i < Array.length; i++) 
            {

            System.out.println("Student " + (i + 1) + ": " + Array[i]);

        }

        // We can also Display array elements using Enhanced For Loop
        System.out.println("\nStudent Marks:");

for (int mark : Array) {

    System.out.println(mark);

}
    scanner.close();


    }
}
