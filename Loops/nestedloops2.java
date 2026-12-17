package Loops;
import java.util.Scanner;
public class nestedloops2 {
    public static void main(String[] args)
    {
        // Nested loop = loop inside another loop
        int rows;
        int columns;
        char symbol;

        Scanner scanner = new Scanner(System.in);


        System.out.println("Enter Number of Rows you want to enter : ");
        rows = scanner.nextInt();

        System.out.println("Enter Number of Columns you want to enter : ");
        columns = scanner.nextInt();

        System.out.println("Enter the Symbol for which you want to test in the loop : ");
        symbol = scanner.next().charAt(0); /*To read a char input from a user in Java, we use 
        scanner.next().charAt(0) because the Scanner class does not have a built-in nextChar() method.

         How It Works

 1) scanner.next(): Reads the next word (as a String) typed by the user up to the first space.
2) .charAt(0): Extracts the very first character (at index 0) from that String and converts it into a char. */

 // Now for loop for the columns
        // for (int i = 0; i <columns; i++) {
        //     System.out.print(symbol);
        // }
        //Enter the number of rows: 2
        // Enter the number of columns: 8
        // Enter the symbol to use: $
        // $$$$$$$$
        // We need to use this for loop as many times as no of rows

        // for loops for rows now
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j <columns; j++) {
            System.out.print(symbol);
            // columns logic (for loop) inner 
        }
        System.out.println();

        scanner.close();
    }
}
}