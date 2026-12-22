package Arrays;
/*Exercise 8 — Calculate sum


Create an integer array containing:

10, 20, 30, 40, 50

Calculate and display the sum of all elements using a normal for loop.

Expected sum: 150 */

class Ex8 {

public static void main(String[] args)
{
    int[] array= {10, 20, 30, 40, 50}; // creating an integer array;

    int sum = 0; // initializing the sum
    
    // Calculating total sum
for (int i = 0; i < array.length; i++) {

    sum = sum + array[i];

}
// displaying Total Sum
 
        System.out.println("Total Sum: " + sum);

}
    
}