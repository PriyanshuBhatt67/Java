package String_Methods_Substring;

public class stringmethods{
    public static void main(String[] args) {
        // STRINGS STARTS FROM  0  index
        String name = "Priyanshu";

        // For getting length of the string

        int length = name.length(); // now we get length , now our left work is to print it
         System.out.println(length);
         /*
         lets clear about string vs character/char-

Character is A single symbol, letter, digit, or space.Typically enclosed in single quotes (e.g., 'A', '5', '?').
String is A collection or sequence of characters.Typically enclosed in double quotes (e.g., "Hello", "A", "").
         */

// For Returning Char at given index - 
        char letter = name.charAt(4);
        System.out.println(letter);

        // For Finding a letter at given index- 
        int index = name.indexOf("a");
        System.out.println(index);

        // For Returns the last index of any letter 
       String Name = "banana";
int lastindex = Name.lastIndexOf("a");
// Index positions: b(0) a(1) n(2) a(3) n(4) a(5)
// lastindex = 5
System.out.println(lastindex);






        // name=name.toUpperCase();
        // System.out.println(name);
        // Returns the string in upper case

        // name=name.toLowerCase();
        // System.out.println(name);
        // Returns the string in lower case

        // We can also eliminate the white space
        // name=name.trim();
        // System.out.println(name);
        // As there are no white spaces in the string hence string gets returned as it is!

        // We can also replace the char with another one
        // name=name.replace("a", "o");
        // System.out.println(name);

        // We can check if the string is empty using isEmpty() method gives boolean result
        // System.out.println(name.isEmpty());
        // Usually use thr loops
        // if (name.isEmpty()) {
        //     System.out.println("Your name is empty  ");
        // }
        // else{
        //     System.out.println("Hello "+name);
        // }

        // We can check if string conatins a character we use contains methods in string
        // if (name.contains(" ")) {
        //     System.out.println("Your name contains a spaces");
        // }
        // else{
        //     System.out.println("Your name dosen't contain any spaces");
        // }

        // We can check if the given string is same as targeted string using equals() method
        // equals method is case sensitive
        if (name.equals("password")) {
            System.out.println("Your name can't be password");
        }
        else{
            System.out.println("Hello "+name);
        }

        // To ignore the case sensitivity use equalsIgnoreCase() to ignore the case sensitivity
           if (name.equalsIgnoreCase("password")) {
            System.out.println("Your name can't be password");
        }
        else{
            System.out.println("Hello "+name);
        }



    }
}

