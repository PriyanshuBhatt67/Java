package Arrays;
/*Exercise 3: Print using loops

Create an array containing 10 numbers.

Print every element using:
- A normal for loop.
- An enhanced for loop. */
public class Exercise3 {
    public static void main(String[] args)
    {
int[] array ={1,2,3,40,5,6,7,8,9,10};

// Now Printing ever Element using a Normal For Loop
System.out.println("Normal For Loop : ");
for(int i=0; i<array.length;i++)
{
System.out.println(array[i]);
}
// Now Printing every element using an Enhanced form of For Loop
System.out.println("Enhanced For Loop");
for(int nums : array)
{
System.out.println(nums);
/* How this Enhanced For Loop work?
 lets understand this statement          for(int nums : array)              
It can be clearly Read like as:

"For every integer element inside the   array    named array, temporarily
 store that element in the variable                                nums."
*/
}
    }
    
}
