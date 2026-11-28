import java.util.Scanner;
public class MathClassEx2 {
    public static void main(String[] args)
    {
// Question is- Given a Sphere/Circle's Radius; we have to return circumference, the area and the volume
//So for the Circumference as we know circumference of circle = 2*Pi*radius,while writing in java as 
// Circumference= 2*Math.PI*radius;  
//And for the area of circle;its pi*radius^2; but in java form is Math.PI *Math.pow(radius,2);
// For the volume of Sphere, its  Volume = (4.0/3.0) * Math.PI*Math.pow(radius,3);
Scanner scanner = new Scanner(System.in);

Double Circumference;
Double Area;
Double VolumeOfSphere;
Double Radius;

System.out.println("Enter Radius");
Radius =scanner.nextDouble();

Circumference = 2*Math.PI*Radius;
Area= Math.PI * Math.pow(Radius,2);
VolumeOfSphere = (4.0/3.0) * Math.PI * Math.pow(Radius,3);
System.out.println("Circumference of Circle is " + Circumference + " cm");
System.out.println("Area of Circle is " + Area + " cm^2");
System.out.println("Volume of Sphere is " +VolumeOfSphere + " cm^3");

System.out.println();
  // If we only wanna display some decimals then we use printf and %f(place holder) [future topic]
        System.out.printf("The circumference of the circle is: %.1fcm\n",Circumference); // %f maa f ko agadi  .1 
        // raakhera decimal paxi ko 1 digit samma dekhauna sakxau,   .2 raakha chae decimal paxi ko 2 digits samma
        System.out.printf("The area of the circle is: %.2fcm²\n",Area);
        System.out.printf("The volume of the Sphere is: %.1fcm³\n",VolumeOfSphere);

scanner.close();
    }
}
