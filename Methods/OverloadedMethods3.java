
package Methods;

public class OverloadedMethods3 {

    public static void main(String[] args) {

        // Method Overloading = Methods that share the same name but have different parameters.
        // Method signature = method name + parameter types.

        // Calling methods with different numbers of arguments

        String pizza1 = bakePizza("flat bread");

        String pizza2 = bakePizza("flat bread", "mozzarella");

        String pizza3 = bakePizza("flat bread", "mozzarella", "pepperoni");

        // Printing the results

        System.out.println(pizza1);
        System.out.println(pizza2);
        System.out.println(pizza3);
    }

    // Method with 1 argument
    static String bakePizza(String bread) {
        return bread + " pizza";
    }

    // Method with 2 arguments
    static String bakePizza(String bread, String cheese) {
        return cheese + " " + bread + " pizza";
    }

    // Method with 3 arguments
    static String bakePizza(String bread, String cheese, String topping) {
        return topping + " " + cheese + " " + bread + " pizza";
    }
}
