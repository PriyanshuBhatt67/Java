package Arrays;
import  java.util.Scanner;
/*Exercise 6 — User Input

Create an integer array of size 5.

Take five numbers from the user using Scanner and store them inside the array.

Display all numbers using a normal for loop.

Concepts: Array, Scanner, for loop, indexing */
public class Ex5 {
    public static void main(String[] args)
    {
    Scanner scanner = new Scanner(System.in);
    int[] marks = new int[5] ; /*  yo garera Memory vitra 5 ota empty positions
     banxa ; which also means ki initally 0 value hunxa ti 5 ota position maa which is total of 4 index
     cuz our total elements is 5 and         total elements - 1 = total index; yesari 5-1 = 4 hunxa 
     and jatro index xa jastae yaha 4 index vane 0 dekhi 4 index sammae Value basinxa
*/
    
// Now taking Uer input using Normal For Loop
     for(int i=0 ; i< marks.length;i++)
     {
    System.out.println("Enter Marks of Student " + (i+1)  );
    marks[i] = scanner.nextInt();/*Here in this line what happens is 
    scanner.nextInt() takes an integer from the user.
 marks[i] identifies the current array position.
 =   assigns the entered integer to that position. */
     }
     scanner.close();


     // Now lets print them using Normal way

     System.out.println("First Student Marks(Or First Number) = "+ marks[0]);
     System.out.println("Second Student Marks(Or Second Number) = "+ marks[1]);
     System.out.println("Third Student Marks(Or Third Number) = "+ marks[2]);
     System.out.println("Fourth Student Marks(Or Fourth Number) = "+ marks[3]);
     System.out.println("Fifth Student Marks(Or Fifth Number) = "+ marks[4]);

     // Yesari ni printing garna sakxau Using For Loop which is advance and useful way
                for(int i =0;i<marks.length;i++ )
                {
          System.out.println("Student "+(1+i) + " Marks = "+ marks[i]);
          
    }
}
}