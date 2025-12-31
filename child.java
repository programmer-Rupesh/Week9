
/**
 * Write a description of class child here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class child extends parent
{
    void sleep()
    {
        System.out.println("This is child class");
    }
    public static void main(String[] args)
    {
        parent obj = new parent();
        obj.call();
        
        
        
        child sc = new child();
        sc.sleep();
      
        sc.call();
    }
    
}