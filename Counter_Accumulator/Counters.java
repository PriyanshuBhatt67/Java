package Counter_Accumulator;

public class Counters {
    public static void main(String[] args)
    {
        /*
        Basically we make A user-defined Variable named   Counter
        which we use to keep track of how many times something happens

        OR 

        Counter is a variable, typically an integer , that changes by a fixed amount - often used to keep 
        track of how many times something occurs or to iterate.
 Or 

  A Counter Usually begins with an initial value; commonly 0 or 1, and Increases(Or Decreases) by a fixed amount
  WhenEver an Event Occurs


        Usually we increase its value by 1 using ++
         */

        // Example is below in which we use counter

        // Program is count numbers divisible by 3  from 1 to 30.

        int counter =0 ;  // we initialize counter with 0 .
        for (int i=1;i<=30;i++)// 1 dekhi 30 samma check garna or 1 dekhi ek ek garera 30 samma ka sabai check garne
         {
if(i%3 == 0) // i ko value divisible by 3 huda maatrae yesh vitra ko code jaha counter xa tyaha jaane otherwise no
{
    counter = counter + 1; /* or counter++ or counter +=counter  , yo line le hamro counter ko value
    lai increase garxa by 1 each time when the if condition is satisfied. and yo logic le haamle yo important line 
    bata aafno answer nikaaleu
*/
}
     }
          
System.out.println("Total Numbers Divisible by 3 from 1 to 30 are : " + counter); // for Displaying
    }
}
