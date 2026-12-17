package MiniProjects;
import java.util.Random;
import java.util.Scanner;
public class NumberGuessingGame {
    // Number Guessing Game
public static void main(String[] args) {
    

    Random random = new Random();
    Scanner scanner = new Scanner(System.in);

    int Guess;
    int attempts=0;
    int min=1;
    int max=100;
// By doing these min and max behaves as variables . min is inclusive and max is exclusive as 100 is exclusive
// so 100 jun max maa xaa yeslai inclusive banauna ko lagi max+1  gareko natra vane 1 to 99 maatra recognised hunthyo
// simply yesto bujhda hunxa that     max + 1    makes   100  number lai inclusive banaune   
int RandomNumber = random.nextInt(min,max + 1); // input liyera RandomNumber naam ko variable maa raakhe

    System.out.println("Welcome to Number Guessing Game");
    System.out.printf("Enter number between %d-%d \n", min , max);

    do{

System.out.println("Enter a Guess");
Guess= scanner.nextInt();
    
      attempts++ ; // shortcut for attempts = attempts + 1;
 if(Guess<RandomNumber)
          {
            System.out.println("Too low try again");
          }   
          else if (Guess> RandomNumber)
          {
            System.out.println("Too High try again");
          }
        else {
            System.out.println("Correct! The Number was " + RandomNumber);
            System.out.println("Successful in the " + attempts + "th  attempt");
        }

    } while( Guess != RandomNumber);


    scanner.close();

}
}

/*
What Happens to the varibale named    attempts        During Execution
Here is the exact lifecycle of int attempts = 0;:

Before the loop (int attempts = 0;):attempts starts at 0 because no guesses have been made yet.

Every time a guess is read (attempts++;):
Right after Guess = scanner.nextInt();, attempts increases by 1:

After 1st guess → attempts becomes 1

After 2nd guess → attempts becomes 2

...and so on for each pass through the do-while loop.

When the guess is wrong (Guess < RandomNumber or Guess > RandomNumber):attempts keeps its 
updated count, and while (Guess != RandomNumber) evaluates to true, running the loop again.

When the guess is right (else block):attempts holds the total number of guesses
 taken (including the winning guess) and is printed in "Successful in the " + attempts + "th  attempt".
  Then Guess != RandomNumber is false, so the loop ends and scanner.close() runs.


*/

/*
Why max + 1 is used in random.nextInt(min, max + 1)
Your comment explains the exact right reason:

In random.nextInt(origin, bound), the first argument (min = 1) is inclusive (can be picked), while 
the second argument (bound = max + 1 = 101) is exclusive (never picked).

Because 101 is excluded, Java generates integers from 1 up to 101 - 1, which is 1 to 100.

Without + 1 (random.nextInt(1, 100)), 100 would be excluded and the range would only be 1 to 99.



*/