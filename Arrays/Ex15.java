package Arrays;
/* 
Exercise 15 — User Input Challenge

Create an array that stores 5 integers.

Take input from the user using Scanner.

Then calculate:
- Maximum number.
- Minimum number.
- Sum.
- Average.
Display all four results.

Concepts: Scanner, arrays, loops, if statements, accumulator.
 */
import java.util.Scanner;
public class Ex15 {
    public static void main(String[] args)
    {
        // at first i have to create an array to store elements
        // and use Scanner as well to take input from users; in order to store user input elements into an array

        int[]  Marks = new int[5]; // Created Array named  Marks that can store upto 5 elements according to question
Scanner scanner = new Scanner(System.in);

// Now writing code to take input from users to store elements that users wants to store in an array
   System.out.println("=====Enter 5 Numbers/Elements/Marks=====");
for(int i =0;i<Marks.length;i++)
{
    Marks[i] = scanner.nextInt();
}

// Now calculating and storing Max number,Min number,Sum and Average. 

int max = Marks[0];
int min = Marks[0];
int sum = 0; // accumulator
// initialize garisake as in previous program garya thiye for further steps
for(int i=0;i<Marks.length;i++) // 0 dekhi jaha samma last index xa tyaha samma Loop chalne
{
    if(max>Marks[i])
    {
max = Marks[i];
    }
    if(min<Marks[i])
    {
        min = Marks[i];
    }

 sum = sum + Marks[i]; // accumulator named Sum used for calculating total sum  of all elements/numbers of an array

}
 // Now aba Average ni Calculate garna xa. As we know that Array ko Average nikaalna vaneko matlab is
 // tyo Array maa vayeko   Whole Elements ko Sum(jun haami le Calculate garisakyau maathi ko code maa) Divided
 // by Total Number of Elements hunxa

 double Average = (double) sum / Marks.length; // La Average ni Calculate gareu


 // Now its time to Display all these four things that question asked me to print
 // and those are min,max,sum,average

System.out.println("Minimum Number is : " + min);
System.out.println("Maximum Number is : " + max);
System.out.println("Sum is : " + sum);
System.out.printf("Average is : %.2f "  ,Average);


scanner.close();
    }
}
