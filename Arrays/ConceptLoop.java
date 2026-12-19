package Arrays;
/*
In Java, both the standard for loop and the enhanced for loop (for-each) iterate over arrays, but the standard loop 
uses an index while the enhanced loop directly accesses each element.

1. Standard for Loop

The standard for loop uses a counter variable (usually i) to track the index
 of each element, starting from 0   upto   array.length - 1.
 */
public class ConceptLoop {
    public static void main(String[] args){
    
    int[] numbers = {10, 20, 30, 40};

for (int i = 0; i < numbers.length; i++) 
{
    System.out.println("Index " + i + ": " + numbers[i]);
}

    
    }
    
//  Standard for Loop is best for Reading or modifying elements at 
// specific positions, looping backward, or skipping elements (e.g., i += 2).
}



/* 
2. Enhanced for Loop (For-Each)


Introduced to make reading arrays cleaner, this loop automatically steps through 
every element from start to finish without needing an index variable.

int[] numbers = {10, 20, 30, 40};

for (int num : numbers) {
    System.out.println("Value: " + num);
}
• How to read it: "For each int num in numbers..."
• Best for: Simply reading or printing every element in order without worrying about ArrayIndexOutOfBoundsException.
*/
