package Counter_Accumulator;

public class Accumulators {
    public static void main(String[] args)
    {
        /*
        An Accumulator aggregates values -  typically in the form of a    running Total/Sum or Product(Here
        Running Sum or Product means Continously Updating Sum or Product as new value is processed)
         matlab ki Accumulator le simply Either Sum maa OR Product maa  Total Values lai Collect garne
         kaam garxa

         Basically it Adds or multiply  Values to build a Total.

         OR
         
         An Accumulator also starts from an initial value(usually 0) but instead of counting,it adds up or Multiply 
         values  each time the loop runs
        
        */

         // Now Lets see Sum and Product Accumulator


        /* 1) Sum(Addtion) Accumulator - This Accumulator Aggregate Values by Adding these Values One by One
        into a Single user-defined Variable(Accumulator/accumulator)


        Note - We Always Initiate Sum accumulator by 0(zero)
        */ 

        // example program(Calculate the Sum of all Numbers from 1 to 10) with use case of Sum Accumulator is below wriiten

       int  sum = 0; //suru maa tw haami le accumulator(sum  raakheko naam) ko value 0 assign garne cuz Sum ko kura xa

       // Now printing all Numbers from 1 to 10 using for loop and Sum Accumulator

        for(int i =1;i<=10;i++)
        {
         sum  = sum  + i;
        }
        System.out.println("Sum is : "+sum);


// 2) Now lets see Product(Multiplication) Accumulator
// Product Accumulator aggregates values by multiplying values one by one into a single variable(Accumulator)
// Note - We always initiate Product Accumulator value by 1(one)

// lets see example program(Calculate Factorial of 5) with use of Product Accumulator

 int fact =1 ;

  for(int i=1;i<=5;i++)
  {
    fact = fact * i;
  }

  System.out.println("Factorial of 5 is : "+fact);
    }
}
