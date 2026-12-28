package Arrays;
/*
Exercise 15 — Find Maximum(maximum number khojna vanya ho among the all available elements)

Create an array:
int[] numbers = {15, 25, 10, 90, 45, 60};


Find and display the largest element using a normal for loop.

Expected answer: 90
 */
public class Ex12 {
    public static void main(String[] args)
    {
int[] numbers = {15, 25, 10, 90, 45, 60};
int max = numbers[0];
 // for finding and storing Maximum number element in an Array using For Loop
for(int i = 0;i<numbers.length;i++)
{
    if(numbers[i]>max)
    {
        max = numbers[i];
    }
}
System.out.println("Max Number in this array is " +  max); // For Displaying Maximum Number 
    }

}
