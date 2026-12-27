package MiniProjects;
/*Array Exercise 11 :

Create a Student Marks Calculator.

Requirements:
1. Store marks of 5 students.
2. Take marks using Scanner.
3. Validate marks between 0 and 100.
4. Display marks of all students.
5. Calculate total marks.
6. Calculate average mark


*/
import java.util.Scanner;
public class StudentMarksCalculator {
    public static void main(String[] args)
    {
 Scanner scanner = new Scanner(System.in);
int[] Students= new int[5]; // created 5 empty slots in memory to store marks of 5 Students in Students variable
 int sum = 0; // initializing sum 

// now for taking marks using Scanner and for loop
System.out.println("--Enter Marks of 5 Students--");
for(int i =0;i<Students.length;i++)

    {
        System.out.println("Enter Marks of Student "+ (i+1) + " : ");
        Students[i] = scanner.nextInt();
        while (Students[i] <0 || Students[i]>=100) {
            System.out.println("Enter Valid Marks");
           Students[i] = scanner.nextInt(); // this line necessary to take input again; if not written this line
           // then this for loop continues forever and only  Enter Valid Marks  seen forever if not exit the VS code
        }
    }
    // now writing code for displaying marks of all Students

    for(int i=0;i<Students.length;i++)
    {
        System.out.println("Marks of Students " + (i+1) + " : " + Students[i]);
    }

    //Calculating Total Marks
    for(int i=0;i<Students.length;i++)
    {
 sum = sum + Students[i];
    }
    // Displaying Total Marks
    System.out.println("Total Marks : " + sum);
 
    // Now Calculating Average Marks
    double Average = (double) sum / Students.length;// Average is the total sum divided by the number of elements.
    //  Casting helps preserve decimal results.


// Now Displaying Average Marks
System.out.println("Average Marks : " + Average);
    scanner.close();
    }
   

}
