package Arrays.Linear_Search;
/*Exercise — User Input Search

Create an array of 10 integers.

Take all elements from the user using Scanner.

Ask the user for a target number.

Search for it using Linear Search.

Display its index or an appropriate not-found message. */
import java.util.Scanner;

public class UserInput_Search {
    public static void main(String[] args)
    {
        int[] numbers = new int[10];
      
        Scanner scanner = new Scanner(System.in);
             
        for(int i = 0; i<numbers.length;i++)
        {
              System.out.println("Enter Element "+ (i+1) + " : ");
        numbers[i] = scanner.nextInt(); 
        }
        // now asking for number to target
        System.out.println("Enter Number to Search ");
        int target = scanner.nextInt();
// for performing linear search
       int foundIndex = -1;

       // now using for loop for linear search
       for(int i =0;i<numbers.length;i++)
       {
        if(numbers[i] == target) // if match the target
        {
             foundIndex = i  ; // then store the current index in foundIndex
             break;
        }
       }
       // now writing code outside the for loop   for checking user input Target gareko element and found index  
       if(foundIndex != -1) // matlab ki yadi Valid index maa Element found hunxa vane    Or
       // yadi target element vetiyemaa(or foundIndex  doesn't equals to  -1  vayemaa).matlab ki valid vaye maa
        {
        System.out.println("Element "+target+ " found at index "+ foundIndex);
       }
       else
       {
        System.out.println("Element not found");
       }
       scanner.close();
    }
}
