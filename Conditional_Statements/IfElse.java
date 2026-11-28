import java.util.Scanner;

class IfElse{
    public static void main(String args[])
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter number");
        int i = scanner.nextInt();

        if (i < 18){
            System.out.println("You are Child");
            scanner.close();
        }
        else
        {
            System.out.println("You are not Child");
        }
    }
}

// Here We can also store the result of i < 18 in a boolean variable first 
//  and pass that variable into      if (isChild).

/* 
import java.util.Scanner;

class NestedIfStatements {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.out);
        System.out.println("enter number");
        int i = scanner.nextInt();

        boolean isChild = i < 18;

        if (isChild) { 
            System.out.println("You are Child");
        } else {
            System.out.println("You are not Child");
        }

        scanner.close();
    }
}
    */
   /*
   Key Details in this boolean data type used code :

boolean isChild = i < 18;:   Evaluates i < 18 once (true or false) and saves it with a clear name.

No   == true     needed:    Since isChild is already a boolean,  if (isChild)   is cleaner and preferred over
 if (isChild == true).

Closing scanner once: Moving scanner.close() after the if-else block closes the scanner whether isChild is true or false.
   */