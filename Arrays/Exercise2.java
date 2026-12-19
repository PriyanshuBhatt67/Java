package Arrays;
/*Exercise 2: Update elements

Create an array:

5, 10, 15, 20, 25

Change the second element to 100 and the fourth element to 200.

Print the updated array. */
public class Exercise2 {
    public static void main(String[] args)
    {
        int[] array = {5,10,15,20,25};
        
        array[1] = 100; // overwriting(making changes/updates to) the second element
        array[3] = 200; // ovrwriting(making changes/updates to) the fourth element

// updated array is below and we print them to show
        System.out.println(array[0]);
        System.out.println(array[1]);
        System.out.println(array[2]);
        System.out.println(array[3]);
        System.out.println(array[4]);
    }
}
