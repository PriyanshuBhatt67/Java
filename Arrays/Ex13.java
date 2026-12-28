package Arrays;
/*Exercise 13 — Find Minimum

Create an array:
int[] numbers = {45, 20, 75, 5, 60, 30};


Find and display the smallest element.

Expected answer: 5 */
public class Ex13 {
    public static void main(String[] args)
    {
        int[] numbers = {45, 20, 75, 5, 60, 30};
 int min = numbers[0];
        //for finding and storing     smallest element/minimum number in an array

         // using for loop for finding
        for(int i=0;i<numbers.length;i++)
        { 
            if(numbers[i]<min)
{
    min = numbers[i];
}
        }
        // now displaying minimum number/smallest element
        System.out.println(" Minimum Number is "+ min);
    }
    
}
