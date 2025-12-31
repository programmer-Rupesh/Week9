
/**
 * Write a description of class calculationsecond here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class calculationsecond extends calculation
{
   void factorial(int a)
   {
       int fact =1;
       for(int i =1; i<=a; i++)
       {
           fact = fact * i;
       }
       
        System.out.println("factorial is :" + fact);  
   }
}