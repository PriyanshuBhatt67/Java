package Conditional_Statements;

public class NestedIf {
   // A nested-if is an if statement inside another if statement. 
   // It is useful when a second condition depends on the first

    public static void main(String[] args)
    {
        int i = 3;

        // Outer if statement
        if (i < 15){
            System.out.println("i is smaller than 15");

            // Nested if statement
            if (i == 10){
                System.out.println("i is exactly 10");
            }
        }
    }
}
/*
Execution Flow of this nested if -

Outer if condition is evaluated first.
If the outer condition is true, the inner if condition is checked.
If the inner condition is also true, its block executes.
Program continues after the nested structure.


*/