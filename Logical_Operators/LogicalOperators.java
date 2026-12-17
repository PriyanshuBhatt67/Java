package Logical_Operators;
public class LogicalOperators {
   public static void main(String[] args)
   {

/*
Logical Operators are used to perform operations like "AND","OR""NOR" which are functions similar
to  AND gate and OR gate in digital electronics
They are used to combine two or more conditions/constraints or to complement the evaluation of the 
original condition under particular consideration.

AND Operator (&&): If( a && b ) [if true execute else don't]
OR Operator (||): If( a || b) [if one of them is true to execute; else don't]
NOT Operator (!): !(a<b) [returns false if a is smaller than b]

OR 

 &&==AND both condition must be true or code wont gets executed(we can evaluate multiple conditions)
 ||=OR   any one  condition must be true or code wont gets executed
 !=NOT  it inverse the statement 
*/
 double temp = 35;
 boolean isSunny = false;

 // For AND Operator
 // if both condition are true then only code gets executed
 if(temp<= 30 && temp>=0)
 {
   System.out.println("Weather is Good!");
 }
// if 3 conditions are true then only code gets executed
if(temp<=30 && temp>=0 && isSunny)
{
   System.out.println("Weather is Good!");
   System.out.println("It is Sunny Outside");
}
// For NOT operator
// !isSunny     it invereses the statement means that if true then makes false and vice versa

else if(temp<=30 &&  temp>=0 && !isSunny)
{
   System.out.println("Weather is Good!");
   System.out.println("It is cloudy and Not Sunny Outside");
}
// For  OR Operator
//Atleast one condition must be true
else if (temp>30 || temp<0)
{
   System.out.println("The Weather is bad");
}
   }

}

