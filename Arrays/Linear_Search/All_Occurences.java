package Arrays.Linear_Search;
/*Exercise 22 — Find All Occurrences

Create this array:
int[] numbers = {10, 20, 30, 20, 40, 20, 50};


Search for 20.

Display every index where 20 occurs.

Also display how many times it occurs.

Expected indexes: 1, 3, 5 | Total occurrences: 3 
*/
public class All_Occurences {
    public static void main(String[] args)
    {
     // Now creating array according to the question
     int[] numbers ={10,20,30,20,40,20,50};

     // Since then the questions asks for searching for element 20. so our target is 20
     int target = 20;
     // since we know about target. not its time for performing linear search
        /*and we don't need  foundIndex  variable that stores an index here, cuz in this program requirement is to 
        count all matching elements(occurence kati vayo targeted element ko sodhya xa)
  Since i am already printing each matching index directly, i remove foundIndex and use count instead. */

     int count = 0; // initializing counter accumulator because have to count all total Occurence 
     // happended according to question

         for (int i =0;i<numbers.length;i++) // index 0 dekhi last samma search garxa array maa
         {
              if(numbers[i]==target) // ani target vetiye maa
              {
                
                  System.out.println(" Element "+ target + " found at index : " + i); // particular targeted element vetida print hune line yo banaye
                  count = count +1 ; // total occurence count garna lai lekheko line
                  // yaha   break  statement prayog garenau, yadi gareko vaye suruwati index maa hamro element 
                  // vetida loop exit hunthyo yadi use gareko vaye ; but we need ki hamro Targeted element array vari
                  // kaha kaha xa
              }
        
         }
         // Now aba total occurence print garne lai lekheko line tala xa
         System.out.println("Total Occurence of our targeted element "+ target + " in this array is : " + count);
        
    }
}
