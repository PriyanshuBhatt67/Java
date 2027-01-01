package Arrays.Linear_Search;
/*Exercise 20 — Element Not Found

Create an array:
int[] numbers = {10, 20, 30, 40, 50};


Search for 100.

Use a foundIndex variable initialized to -1.

Display "Element not found!" when no match exists. */
public class Element_NotFound {
    public static void main(String[] args)
    {
        int[] numbers = {10,20,30,40,50};
        int foundIndex = -1; // default yo raakya xau hamle yaha
        /*
        We are telling our program:
"I'm initializing the index variable with -1 because I haven't found the target element yet."

Remember:
- -1 = Element not found (our chosen convention).
- 0 or greater = Element found at that index.
Java doesn't automatically give -1 this meaning. We programmers choose it as a special value 
because it cannot be a valid array index. -2 ,-3,-5 can also be used but we many programmers choosed -1 for simplicity*/

        int target = 100;
        // searching for 100 using linear search that i know, Performing Linear Search
        for(int i =0;i<numbers.length;i++) 
        {
            if(numbers[i] == target ) //  If hamro target sanga milyo
            {
                foundIndex = i; // tespaxi foundIndex variable maa tyo target acheive vayeko index(i) ko value 
                // assign garne
                break;/*In Java, break is a keyword that immediately stops a loop (for, while, do-while) or exits a 
                switch statement, jumping straight to the first line of code after that block. */
            }
           
        }
        // Now Checking Whether the Element found or not
        if(foundIndex != -1) // Yadi foundIndex ko value -1 wa Invalid hudaina vane 
        {
              System.out.println("Element "+ target +"found at index : "+ foundIndex); // then yo print hune

        }
        // natra vane else statement print hune
          else
          {
            System.out.println("Element not found!");
          }
    }
}
