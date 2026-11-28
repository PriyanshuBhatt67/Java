public class printf2 {
    // we can also define printf() as an optional method to control,format and display text to console
    // windows
    // printf() vitra generally yo bujhne Two Arguments = Format String + object/variable/value
// OR In Java, System.out.printf() is used to print formatted strings to the
//  console using format specifiers as placeholders for variables.

   // Syntax is    System.out.printf(format, arguments); Where the

   /*
• format=  A string containing text and format specifiers (starting with %).
• arguments=  The variables or values that replace the format specifiers in order.
(Note: printf() does not automatically move the cursor to
 a new line like println(). You must add \n or %n manually.)   
   
 */


 /*
 The syntax %[flags][width][.precision][specifier-character] is Java's format specifier pattern used 
 in methods like System.out.printf(), String.format(), and the java.util.Formatter class
  to control how variables are formatted into text.


Only the % sign and the specifier-character are required; everything in brackets is optional.

1. [flags] (Optional)

Flags modify the output's alignment, padding, or sign:
• -. Left-justifies the output within the given width (default is right-justified).
• +. Forces a + or - sign to be shown for numeric values.
•   (space). Adds a leading space for positive numbers and a - for negative numbers.
• 0. Pads numbers with leading zeros instead of spaces (requires a width).
• ,. Adds locale-specific grouping separators (e.g., 1,000,000).
• (. Encloses negative numbers in parentheses instead of using a minus sign.
• #. Uses an alternate form (e.g., adds 0x for hex or forces a decimal point for floats).

2. [width] (Optional)

• Minimum characters. A positive integer setting the minimum number of characters to output. If the value is shorter than the width, it gets padded with spaces (or zeros if the 0 flag is used). If the value is longer, it will not be truncated.

3. [.precision] (Optional)

Preceded by a dot (.), its behavior depends on the data type:
• Floating-point numbers (f, e). Sets the exact number of digits after the decimal point (rounds the value).
• Strings (s). Sets the maximum number of characters to output (truncates the string).
• Integers (d). Not allowed; throws an IllegalFormatPrecisionException.

4. [specifier-character] (Required)

Defines the data type being formatted (uppercase versions like %S or %X convert the output to uppercase):
• d. Decimal integer (int, long, short, byte)
• f. Floating-point number (float, double)
• s / S. String
• c / C. Single character (char)
• b / B. Boolean (true or false)
• x / X. Hexadecimal integer
• o. Octal integer
• e / E. Scientific notation
• t / T. Date/time (must be paired with a suffix like %tF or %tT)
• n. Platform-independent newline (prefer %n over \n in format strings)
• %. Escapes and prints a literal % sign (%%)
 
 
 
 */


// Output: 00042



    public static void main(String[] args) {
        double price = 1234.567;
        String item = "Keyboard";

        // Left-align string in 12 chars, comma-group & round float to 2 decimals in 10 chars
        System.out.printf("%-12s: $%,10.2f%n", item, price);
        // Output: Keyboard    : $  1,234.57

        // Zero-pad an integer to 5 digits
        System.out.printf("%05d%n", 42);
        // Output: 00042

        // Truncate a string to 4 characters. Truncate means to shorten/Make short
        System.out.printf("%.4s%n", "JavaProgramming");
        // Output: Java
    }
}


