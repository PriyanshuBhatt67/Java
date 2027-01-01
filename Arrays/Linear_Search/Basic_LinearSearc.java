package Arrays.Linear_Search;
/*Exercise — Basic Linear Search


Create an array:
int[] numbers = {15, 25, 35, 45, 55};

Search for 35.

Display its index.

Expected result: Index 2 */
public class Basic_LinearSearc {
    public static void main(String[] args)
    {
        int[] numbers = {15,25,35,45,55}; // here created an array according to the question
        
        // Now need to write code for Searching at which index does the Element 35 lies according to the question

        // For this, we use the   for loop

        for(int i = 0; i<numbers.length;i++) // yo loop 0 index dekhi last samma khojna janxa. yei ho linear Search
        {
            if(numbers[i]==35) // and yadi Array ko tyo index maa hamro target 35 milyo(achieve) vayo vane
            {
                System.out.println("Found Element 35 at Index : " + i); // then yeti index maa vetayau vanera Output dekhaune
            }
        }

        System.out.println(" ");
}

}

        // System.out.println("===Better Way===");

        /*
        
        public class Basic_LinearSearc{
        public static void main(String[] args)
        {
          int[] numbers = {15, 25, 35, 45, 55};

          int target = 35;


          for(int i=0;i<numbers.length;i++)
          {
          
          if(numbers[i]==target)
          {
          System.out.println("Element "+ target + " is found at index "+ i );
          break; // yo use gareko so that Particular Array maa Targeted Element pailo choti nearest element mae
          // rukos and further index haru maa tyo same element huda ni print na hos vanera  break  use gareko
          }
          
          }
        }
    
        }
        
        
        
        
        
        */

    