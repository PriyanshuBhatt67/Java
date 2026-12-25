package Arrays;
/*Exercise 9 — Calculate average

Create an array containing:

75, 85, 90, 65, 95

Calculate and display the average.

Expected average: 82.0 */

public class Ex9 {
    public static void main(String[] args) {
        int[] numbers = {75, 85, 90, 65, 95};
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }

     // (double) temporarily converts   sum     value from int to double.
// Java then converts    numbers.length      to double automatically,
// so we get decimal division. Without the cast,     the  int / int would make no decimal in our output
 double average = (double) sum / numbers.length;
/*
Ali detail maa vannu parda yesto hunxa ki This line calculates the average without losing the decimal part. 
After your loop, sum is 410, and Java works like this:

(double) sum converts the value 410 to 410.0 ,  This is called manual type casting, and the variable 
 sum itself stays an int.

numbers.length       is the number of elements in the array, which is 5 as we can see

In 410.0 / 5, one side is a double, so Java also treats 5 as 5.0 and does decimal division, giving 82.0,

double average = stores that result in a new variable.    
    */

        System.out.println("Average: " + average);
    }
}

