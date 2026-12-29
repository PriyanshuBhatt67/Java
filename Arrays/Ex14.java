package Arrays;
/*
Exercise 14 — Find Both

Create an array:
int[] numbers = {35, 80, 15, 95, 45, 5, 70};


Find both:
- Maximum element.
- Minimum element.
Try to accomplish both using just one loop.

Expected maximum: 95 | Minimum: 5 
*/
public class Ex14 {
    public static void main(String[] args)
    {
        /*So Question le haami lai Eutae Program maa Maximum Ra Minimum Element from Given Array 
        Nikaalne(Output maa Display Garna) Code lekhna vanya xa */

        int[] numbers = {35,80,15,95,45,5,70}; // Array named   numbers  ra tesma Elements haalisake
 
 // Now Minimum ra Maximum element nikalna ko lagi Paile Minimum ra Maximum Element lai find garne Code paryo

 // tesko lagi haami le
 int max = numbers[0]; /* suru maa max ra min naam ka variables maa array(numbers) ko 0 index(means first element ) 
 haalnu paryo(Initialize garnu paryo) . cuz yinlai Basis maanera further steps garxau */ 
   int min = numbers[0]; 

  for(int i=0;i<numbers.length;i++) // 0 dekhi last index of array samma loop jhumauxau
  {

    if(numbers[i]> max) /* ani yo code ko logic le yesto garxa ki   if tyo array(jastae numbers[i]) maa vayeko kunae 
    index ko value  max  maa already initialize gareko vanda thulo vayo vane
    */{
 max = numbers[i]; /* then simply automatically array(jastae numbers[i]) ko tyo index maa vayeko value   max  ko new 
 value banauxa(store garxa) */
    }
    if(numbers[i]<min)/* yo pani testae ho , just ali different. yadi hamro array maa vayeko kunae particular index
    ko value   haamle initialize gareko  array(jastae numbers[i] in this example) vanda Syano/Small vayo vane
    
    */
    {
min = numbers[i]; /* then simply yo line of code le yesto garxa ki automatically hamro array(jastae numbers[i]) ko tyo
index maa vayeko value lai    min    ko new value banauxa(store garxa)*/
    }
}
// Loop sakiye paxi hun Max ra Min Elements ko values store vaye ni 
// Now Printing them with code that is below
    System.out.println(" Maximum Element is " + max + " and Minimum Element is " + min);
  }
    }

 