package String_Methods_Substring;

public class Substring {
    public static void main(String[] args) {
        

// Substring() = A Method used to extract a portion of a string
// prayog chae yesari garna sakxau ki kunae pani   variable maa  .substring(star,end);  wala scenario laagne    
String Email = "bhattbd83@gmail.com";
String Username = Email.substring(0,9)  ; // end index maa jastae yaha 7 raakhyo vane 
// yo bujhne ki this number is excluded matlab yesh vanda 1 syano index samma garne ho
System.out.println(Username); 

String Domain=Email.substring(9,19 );
System.out.println(Domain);
  /*  String domain=email.substring(9);    yesto ni this also works only for this string 
  but  its not flexible 
        As if the email changes it fails as 19 is excluded
*/

/*

     As we are determining the domain and username by manually ; but we can do it automatically 
     as well using the string method we are going to use the indexOf()
     see Substring2.java
*/
}

}