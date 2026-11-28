import java.util.Scanner;
public class MathClassEx2Test {
    

    public static void main(String[] args) {
        Double Circumference;
        Double Area;
        Double VolumeOfSphere;
        Double Radius;
 System.out.println("Enter Radius Value : ");
 Scanner scanner = new Scanner(System.in);
        Radius= scanner.nextDouble();

        Circumference = 2 * Math.PI * Radius;
            Area = Math.PI * Math.pow(Radius,2);
        VolumeOfSphere = (4.0/3.0) * Math.PI * Math.pow(Radius,3);

        System.out.println("Value of Circumference of Circle is " + Circumference);
        System.out.println("Value of Area of circle is " + Area);
        System.out.println("Value of Volume of Sphere is " + VolumeOfSphere);

        scanner.close();


        
    }
}