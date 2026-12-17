package Loops;

public class nestedloops {
    public static void main(String[] args)
    {
        /*Nested Loops = A loop inside another loop. Any kind of loop inside another loop is 
        Nested Loop . Often use in Matrices and DSA as well
 */
for(int i=1;i<=10;i++)
{
System.out.print(i + " ");
}
/* So What if we wanna do this 3 times like print this numbers sequence 3 times from 1 to 10
So we can copy paste the code and do like this */
System.out.println();

for(int j=1;j<=10;j++)
{
    System.out.print(j + " ");
}
System.out.println();
for (int i=1;i<=10;i++)
{
    System.out.print(i+ " ");
}
 System.out.println();
 /* Here we repeated the code many times and created many lines; in programming; it is not good practice
 to write many lines of code for repetitive task. So to fix this issue; we use Nested loops
 like we can create a for loop inside another for loop to get exact output like from which we got
 the output from upper code
  */
 for(int i=1;i<=3;i++)
{
    /*
    if we are declaring/initializing a loop inside another loop then can't declare same 
    index inside nested loop jastae here we can't again use     int i   for this loop
    cuz  its inside another loop(nested loop maa xa)
    */
for(int j=1;j<=10;j++){
    System.out.print(j +" ");
}
System.out.println();
}    }
}
