package Loops;

import java.util.Scanner;

public class WhileLoops {
    public static void main(String[] args) {
        
        // While Loop : repeat some code forever untill the given condition is not satisfied

        Scanner scanner = new Scanner(System.in);
        String name = ""; // yaha haami le empty string banayau

   /* if (name.isEmpty()){ // isEmpty() method prayog garera yo hunu means jaba samma 
      System.out.print("Enter your name:")     
   name = scanner.nextLine();
    }

  System.out.print("Hello " + name)
    

        // Output  if user enters its name
        //Enter your name:priyanshu
        // Hello priyanshu

        // output if user dosent enters his name?
        // Enter your name:
        //Hello                               maatra print hune  but we don't want user to input nothing/empty

        // So To prevent user from preventing skipping the prompts

        // Therefore We use while loops
   
*/ 


while (name.isEmpty()) {
    System.out.println("Enter your name: ");
    name = scanner.nextLine();
    
}
System.out.println("Hello "+ name);

// Here in Upper code Run this will code forever until the codition is false(not satisfied)
        //This is useful but we should be cautious about one thing infinite loop!
        // for eg:

    
    
    
        while (1==1) {
            System.out.print("Help I'm stuck in a loop forever!");
        }
    }
}