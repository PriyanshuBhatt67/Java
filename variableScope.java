

public class variableScope {

    // ==========================================
    // 1. CLASS VARIABLE (STATIC VARIABLE)
    // ==========================================

    // Declared inside the class but outside methods hunxa
    // Shared by all objects of this class.

    static int classVariable = 100;


    // ==========================================
    // 2. INSTANCE VARIABLE
    // ==========================================

    // Declared inside the class but outside methods.
    // Each object gets its own separate copy.

    int instanceVariable = 200;


    // ==========================================
    // MAIN METHOD
    // ==========================================

    public static void main(String[] args) {

        // ==========================================
        // 3. LOCAL VARIABLE
        // ==========================================

        // Declared inside main().
        // Accessible only within its scope.

        int x = 10;

        System.out.println("Local variable in main(): " + x);


        // Calling another method
        doSomething();

        // The original x in main() is still 10.
        System.out.println("x in main() after doSomething(): " + x);


        // ==========================================
        // 4. METHOD PARAMETER
        // ==========================================

        // Passing the local variable x as an argument.
        displayNumber(x);


        // ==========================================
        // 5. STATIC / CLASS VARIABLE
        // ==========================================

        System.out.println("\nClass variable before change: "
                + variableScope.classVariable);

        changeClassVariable();

        System.out.println("Class variable after change: "
                + variableScope.classVariable);


        // ==========================================
        // 6. INSTANCE VARIABLE
        // ==========================================

        // Creating two separate objects.

        variableScope obj1 = new variableScope();
       variableScope obj2 = new variableScope();

        // Changing instance variables independently.

        obj1.instanceVariable = 300;
        obj2.instanceVariable = 500;

        System.out.println("\nObject 1 instance variable: "
                + obj1.instanceVariable);

        System.out.println("Object 2 instance variable: "
                + obj2.instanceVariable);


        // ==========================================
        // 7. BLOCK VARIABLE
        // ==========================================

        // Variable declared inside an if block.
        // Accessible only within this block.

        if (true) {

            int blockVariable = 50;

            System.out.println("\nBlock variable: " + blockVariable);

        }

        // blockVariable cannot be accessed here.
        // System.out.println(blockVariable); // ERROR!

    }


    // ==========================================
    // ANOTHER METHOD: LOCAL VARIABLE
    // ==========================================

    static void doSomething() {

        // This x is different from the x in main().
        // Both variables have separate local scopes.

        int x = 20;

        System.out.println("Local variable in doSomething(): " + x);

    }


    // ==========================================
    // METHOD PARAMETER
    // ==========================================

    static void displayNumber(int number) {

        // number is a method parameter.
        // It receives a copy of the value passed by main().

        System.out.println("Received parameter value: " + number);

    }


    // ==========================================
    // CHANGING THE CLASS VARIABLE
    // ==========================================

    static void changeClassVariable() {

        // Static methods can directly access static variables.

        classVariable = 400;

    }

}
