package Methods;

public class Methods2 {
    // Program executes from here
    public static void main(String[] args)
    {
// Methods = block of reusable code which is executed when it is called 
// we can write a code inside an method one time and can reuse many times as we wish to do 

String name = " Priyanshu";
int age = 21;

/*we can pass arguments to the methods i.e. sent info from one method to another! these are known 
as arguments(value/variable) */ 
happybirthday(name,age);
// We need a matching set of parameters for both the methods
// we can have both the parameters name different or same ; no worries!
// Names of the Parameters can be different from the arguments!
// just it should be in order and the datatype should be correct

    }
static void happybirthday(String name, int age)
{

    System.out.println("Happy birthday to you Keta!");
    System.out.printf("Happy Birthday to you dear %s \n", name);
    System.out.printf("You are %d years old",age);
    System.out.println("Happy Birthday to you Keta!");
}


}
