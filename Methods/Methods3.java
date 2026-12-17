package Methods;

public class Methods3 {
    public static void main(String[] args)
    {

     // Methods= Block of reusable code that is executed when it is called
     
     //Methods also have capabilities to return a value
     double result = square(3);
     System.out.println(result);
     System.out.println(square (3));

     System.out.println(cube(3));
     
     String fullname = getFullName("Priyanshu","Bhatt");
     System.out.println(fullname);


    int age=21;
    if (ageCheck(age)==true) {
        System.out.println("You may signup!");
    }
    else{
        System.out.println("You must be 18+ to sign up");
    }

}

static double square(double number){
    return number*number;
}

static double cube(double number){
    return number*number*number;
}

 static String getFullName(String first,String last){
    return first+" "+last;
}

static boolean ageCheck(int age){
if (age>=18) {
    return true;
}
else{
    return false;
}
}

    }
