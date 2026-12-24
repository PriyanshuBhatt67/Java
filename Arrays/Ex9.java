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

      double average = (double) sum / numbers.length;
    

        System.out.println("Average: " + average);
    }
}

