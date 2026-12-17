package Methods;

public class Methods {
    // 1. Defining the method
    // 'static' lets us call it directly from main(Or can be said as belongs to the class itself, so we can call it
    //           without creating an object first)
    // 'void' means this method does Not return any value; just performs an action(printing)
    static void sayHello() {
        System.out.println("Hello! Welcome to Java.");
        System.out.println("Methods save you from rewriting code.");
        System.out.println("------------------------------------");
    }

     // The program starts executing from here
    public static void main(String[] args)
    {
// 2. Calling the method

/* Every time we write sayHello(), Java jumps to the method,
 runs the code inside it, and then returns here. */
        sayHello();
        sayHello();
        sayHello();

        
    }
}
