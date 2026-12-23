package TypeCasting;
/*Type casting in Java or any OOP langauge means converting a value from one data type to another—like turning a whole number 
(int) into a decimal (double), or squeezing a decimal into a whole number. In more simple way if say then we Assign
a Value of One Data Type to variable of Another Data Type */
public class typecasting {
    public static void main(String[] args)
    {
// In Java we have 2 Casting Types, Widening Casting and Narrowing Casting

/* Widening Casting - Widening Casting(also called Implicit or Automatic type conversion) is when java automatically
converts a smaller data type into a larger compatible data type without we write a Cast Operator. 
                          
Conversion Order (Primitives)

Java follows two widening paths for numeric primitives (plus char, which stores unsigned UTF-16 code units):
• Integer chain: byte (8-bit) → short (16-bit) → int (32-bit) → long (64-bit) → float (32-bit) → double (64-bit)
• Character chain: char (16-bit) → int → long → float → double
Notice that short and char don't widen into each other automatically because short can hold negative numbers
 while char cannot. boolean never participates in numeric casting.
*/



int myInt =23;
double myDouble= myInt; // yaha Automatic TypeCasting vayo, means int to double maa automatically gayo just assign garda
// to variable of data type double

System.out.println(myInt);
System.out.println(myDouble); // double value  aaune vayo


// similarly yesari 

   int count = 42;
        long bigCount = count;      // int -> long (automatic)
        double decimal = bigCount;  // long -> double (automatic)

        char letter = 'A';
        int code = letter;          // char -> int (automatic, ASCII/Unicode 65)

        System.out.println(count);    // 42
        System.out.println(bigCount); // 42
        System.out.println(decimal);  // 42.0
        System.out.println(code);     // 65


      // Now , Another is Narrowing Casting

      /*Narrowing casting(also called Explicit Type Casting) in java       is basically Manually Converting larger
      data type into smaller one by putting the target into paranthesis , like       (int)value

      Because a smaller type can't always hold everything a larger type stores, Java refuses to do this automatically
       and makes us write the cast so that it means that we are acknowledging potential data loss

      
Conversion Order & Syntax

The typical narrowing direction moves from widest to narrowest:

double (64-bit) -> float (32-bit) -> long (64-bit) -> int (32-bit) -> char (16-bit) -> short (16-bit) -> byte (8-bit)

(Note: long uses 64 bits and float uses 32 bits, yet float -> long still counts as narrowing because long can't
 represent decimals or float's full magnitude. Also, int to char requires an explicit cast even 
 though a small positive number fits, because char is unsigned and short/byte are signed.)
      */

 // example of Narrowing Type Casting is below

 double myThulo =23.0;
 int mySyano = (int) myThulo; // Here doing Manual Type Casting: double to int

 System.out.println(myThulo);
 System.out.println(mySyano); // manually type cast vayeko value yo line le garda print hune

 // some other examples of narrowing type casting
  double price = 9.78;
        int wholePrice = (int) price; // Manual narrowing cast

    int codeho = 88;
char letterho = (char) codeho; // 88 maps to 'X'

System.out.println(wholePrice); // 9
System.out.println(letterho);   // X
}
}