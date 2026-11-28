public class MathClass {
      public static void main(String[] args) {
   System.out.println(Math.PI);
   System.out.println(Math.E);
   // Here in upper last 2 line code can see that Math is the
   //  Class & PI and  E are the Methods in this Math Class
   
   //  Math Class Provides static methods for various mathematical operations 
   // such as sqrt(), pow(), abs(), max(), and random()


   // lets explore some Math Classe's Methods

   double Result;
   Result = Math.pow(2,5);
// pow is also the  Method in Math Class, here the Math.pow(2,5) 
// means 2^5 which output is 32.0 cuz 32.0 aaunu ko reason is haami 
// le double data type maa haami le banako Result variable raakheko, int raakhya vaye just 32 dekhauthyo
   System.out.println(Result);

// La aba baaki Methods ni herda Result naam kae variable maa rakhau(aru ni raakhna sakxau
// but for convinence aile lai yesae Result naam ko variable maa rakhau & double data type mae xa)

Result=Math.abs(-8);
System.out.println(Result);

// here abs is also method in Math Class &  gives the absolute value(haami le Result vanne variable
// lai double DataType vitra raakhekole our output will be 8.0.  )

// Ek important kura Note garnu parne yo hoki Haami le jastae kunae Variable like yesae maa ni jastae
// Result vanne Variable Create garera  teslai Double vanne DataType maa raakhya xau ni; ho bujhnu parne
// kuro ke ho vane Haami le some variable(like yaha Result vanne variable) lai kunae DataType(like double)
// maa raakheu ni & Math Class ko method ni prayog gareu(jasari suru maa pow() method); tespaxi
// haami le yo same Variable(Result) lai tala ko code maa kunae Naya/New DataType(like int) raakhne

// yadi prayas garxau vane   IDE le   int Result    lekheko line maa  Duplicate local Variable    
// vanne error batauxa & code execute gareu vane tw
// error aayi halxa,Matlab ki aile jastae yo tala ko code bata comment symbol hatayo vane code le error dine xa 


/*int Result;
Result=Math.abs(-5);
System.out.println(Result);
*/


// Lets look at Another Method of Math Class which is sqrt() method which gives Square root 
Result = Math.sqrt(9);
System.out.println(Result);

// Another is 
Result = Math.round(5.14);
System.out.println(Result);
// Note: If the fraction is less than 0.5 then the number is
//  rounded down and if the fraction is more than 0.5 then the number is rounded up.

// here in this code above we can seee that we put 5.14 then according to rules it will be 5(but yaha
//  Result vanne variable maa raakhekole & hamro yo Result vanne Variable  double DataType maa raakhekole
// yaha chae hamro Output will be     5.0 ) . but we can create another variable with   int   DataType as well
// & teso garera  Math.round()  use garne ho vane & print garne ho vane our   Output will be   5.

Result=Math.ceil(3.14);
    // ceil is also a method in the Math class used for rounding of a number thr upper ceiling.
    // So here the output will be 4.0    here
   System.out.println(Result);

   Result = Math.floor(3.14);
   // floor is also a method in Math Class used for roudning of a number thr lower ceiling
   // here the output will be    3.0
   System.out.println(Result);

   //  Lets see max() & min() methods as well

   Result = Math.max(5,8);
   // max() method is used to find maximum value between two given numbers
   // yaha aafae ni easily anumaan lagauna sakxau ki the Output will be   8.0 cuz double DataType 
   // use garya xau; int maa raakhya vaye 8 aauthyo
   System.out.println(Result);


   Result =Math.min(5,8);
   // here the min() is used to find minimum value between two given numbers
   // Yaha ni aafae easily anumaan lagauna sakxua Output, here the Output will be   5.0 cuz DataType double xa
   // , int DataType maa raakhya vaye output will be        5
   System.out.println(Result);


   }
}
