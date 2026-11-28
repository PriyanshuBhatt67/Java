public class TernaryOperator {
    
    public static void main(String[] args) {
/*
Syntax is 
variable = (condition) ? expression_if_true : expression_if_false;

How It Works

• Condition (Expression1). Evaluates to a boolean (true or false).
• True branch (Expression2). Runs and returns its value if the condition is true.
• False branch (Expression3). Runs and returns its value if the condition is false.
• Type compatibility. Both return expressions must evaluate to types compatible with the variable receiving the result.

*/
        int n1 = 6, n2 =80;
        int max = (n1 > n2) ? n1 : n2;
        System.out.println("Largest number is = " + max);
    }
}
