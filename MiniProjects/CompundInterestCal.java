package MiniProjects;
import java.util.Scanner;
public class CompundInterestCal {
   public static void main(String[] args)
   {

// Now i will make Compound interest calculator

Scanner scanner = new Scanner(System.in);

double CompoundedAmount;
double principal;
double rate;
int n; // n= number of times interest is compounded per year
double t; // time in years


System.out.println("Enter principal");
principal= scanner.nextDouble();
System.out.println("enter rate in (%) ");
 rate = scanner.nextDouble()/100;
// dividing by 100 beacuse we want the rate in decimal

System.out.println("enter the number of times compounded per year ");
n=scanner.nextInt();
 System.out.println("enter time ");
 t=scanner.nextInt();

 CompoundedAmount = principal* Math.pow((1+ rate/n),n*t);
 System.out.printf("so Total amount is %.2f",CompoundedAmount);

scanner.close();




   } 
}

/*
OR could also write the program as 

import java.util.Scanner;

public class CompoundInterestCal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter principal: ");
        double principal = scanner.nextDouble();

        System.out.print("Enter annual rate (%): ");
        double rate = scanner.nextDouble() / 100; // Convert percentage to decimal

        System.out.print("Enter number of times compounded per year: ");
        int n = scanner.nextInt();

        System.out.print("Enter time (in years): ");
        double t = scanner.nextDouble();

        double compoundedAmount = principal * Math.pow(1 + rate / n, n * t);
        double interestEarned = compoundedAmount - principal;

        System.out.printf("Compounded Amount: %.2f%n", compoundedAmount);
        System.out.printf("Compound Interest Earned: %.2f%n", interestEarned);

        scanner.close();
    }
}










*/
