package Arrays;
/*Exercise 4: Calculate array length

Create an array containing 7 integers and print:
- Total number of elements.
- First index.
- Last index.
 */
public class Exercise4 {
    public static void main(String[] args)
    {
        int[] array = {1,2,3,4,5,6,7,};
        // Now printing Total Number of elements
        System.out.println("Total Number of Elements : " + array.length);
        System.out.println("First index : 0"); // printing first index
        System.out.println("Last index : " + (array.length - 1)); // printing last index
    }
    
}
