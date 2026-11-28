package Conditional_Statements;

import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter day number (1-7): ");
        int day = scanner.nextInt();

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day number");
        }

        scanner.close();
    }
}

/*
Syntax -

switch(expression)
{
case value1 : 
//statements to run if expression equals value1 
break; // optional: stops execution from falling to value2 and yestae kura arko value(like value2) maa break ko lagi ni


// ek prakaar le yesto ni garna sakinxa :
case value2:
case value3:
    // it is known as Shared Block : which runs if expression equals either value2 or value3
    break;

    default:
        // optional : runs if no cases matches

}





*/