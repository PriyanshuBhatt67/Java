
package Methods;

public class OverloadedMethods2 {

    public static void main(String[] args) {

        // Method Overloading = Methods that share the same name but have different parameters.
        // Method signature = method name + parameter types.

        // Calling method with 2 arguments
        System.out.println(add(1, 2));

        // Calling method with 3 arguments
        System.out.println(add(1, 2, 3));

        // Calling method with 4 arguments
        System.out.println(add(1, 2, 3, 4));

    }

    // Method with 2 arguments
    static double add(double a, double b) {
        return a + b;
    }

    // Method with 3 arguments
    static double add(double a, double b, double c) {
        return a + b + c;
    }

    // Method with 4 arguments
    static double add(double a, double b, double c, double d) {
        return a + b + c + d;
    }
}
