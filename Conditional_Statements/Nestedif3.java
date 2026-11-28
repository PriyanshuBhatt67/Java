package Conditional_Statements;

public class Nestedif3 {
    
        public static void main(String[] args) {
        boolean isStudent=false;
        boolean isSenior=false;
        double price=9.99;

        if(isStudent){
            /*
           here the          if (isStudent)            is a conditional check that tests
            whether the boolean variable isStudent currently holds true.

Because isStudent is already a boolean (true or false), Java does not need == true—the variable itself is the condition.

How It Works
When isStudent is true: The condition passes, and Java runs the code inside { ... } right after if (isStudent).

When isStudent is false: The condition fails, so Java skips the if block and moves to the matching else if, else, or the next line after the if block.
            
            */
            if(isSenior){
              System.out.println("You get a senior discount of 20%");
              System.out.println("You get a student discount of 10%");
              price*=0.7;
            }
            else{
            System.out.println("You get a student discount of 10%");
            // price=price*0.9;
            price*=0.9; //Shortcut
            }
        }
        // java jumps directly to here outer else cuz suru mae false value halya xa and obviously if block lai skip garera bigger possible else wa elseif tira jaane ho
        else{
          if(isSenior){// yaha ni yo if wala execute hudaina cuz isSenior= false halya xau
              System.out.println("You get a senior discount of 20%");
              price *=0.8;
          }
          else{ // So yeshma ni else maa jaane vayo cuz value false haalya thiye
            price*=1; // 9.99 * 1 = 9.99 
          }
        }
        System.out.printf("The price of a ticket is: $%.2f",price); // and hence output yei $9.99 ho
    }
    
}

