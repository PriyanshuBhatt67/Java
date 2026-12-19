package Arrays;
/*
Exercise 1: Create an array

Create an integer array containing these values:

10, 20, 30, 40, 50

Print the first, third and fifth elements.
*/
public class CreateArray {
    public static void main(String[] args)
    {
 /*Syntax for creating an array in java -
 dataType[] arrayName; // Preferred Java style
dataType arrayName[]; // Valid, but less common

 */
 int[] array = { 10,20,30,40,50};
  System.out.println(" First Element : " + array[0]); // Printing 1st element. in order to access element and printing it,
  // we need to  know about the index. jastae 1st element print garna vanya xa ni; 
  // Position of Index= Element position - 1 .   So 1st element print garna ko lagi tesko index ho  index = 1-1=0 
  // yei index number lai tyaha array variabke maa raakhne and print garne.and printing ko kura arrays ka aru elements ko lagi ni same ho
  System.out.println(" Third Element : " + array[2]);
  System.out.println(" Fifth Element : " + array[4]);

    }
}

/* What is an Array?
- An Array is a Data Structure that stores multiple values of the same declared datatype under a single variable
name. Each element is accessed using its index

   OR
- An Array is the fundamental data structure that stores a fixed-size collection of elements of the same data type
in contiguous(adjacent) memory location.


 -- Arrays can store primitive values or references to objects.
 -- The length of an array is fixed once it is created.
 -- Array indexing starts from 0


Why Arrays Matter:

• Fast Access (O(1)) : Because elements sit right next to each other in memory, the computer calculates any element's 
exact memory address instantly using the formula: Base Address + (Index × Size of Data Type).
• Cache Friendliness : Contiguous storage takes advantage of CPU caching, making sequential 
iteration through loops very fast.
• Fixed Capacity : In most statically typed languages, an array's size is locked once created, meaning inserting or 
deleting items in the middle requires shifting elements.


*/
