package Arrays;
import java.util.Scanner;
/*Exercise 12 — User input

Create an array of 5 integers.

Take five numbers from the user using Scanner.

Calculate and display:
- Sum of all elements.
- Average of all elements. */
public class Ex10 {
    public static void main(String[] args)
    {
Scanner scanner = new Scanner(System.in);

 int[] array = new int[5];/*• Left side     (int[] array)     le declares a variable named array that holds an 
 array of int values.
 
 Right side   (new int[5])      lecreates space in memory for 5 int values. */
         int sum = 0;
System.out.println("Enter 5 Integers");
for(int i =0;i<array.length;i++)
{
array[i] = scanner.nextInt();
}


        System.out.println("Enter 5 integers:");
        for (int i = 0; i < array.length; i++) {
            array[i] = scanner.nextInt();
            sum += array[i];
        }

        double average = (double) sum / array.length;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

    
scanner.close();
    }
}
