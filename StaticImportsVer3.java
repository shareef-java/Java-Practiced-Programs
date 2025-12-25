import static java.lang.Math.*; // applies to static field and method 
import static java.lang.Math; // ERROR 
class StaticImportsVer3
{
   public static void main(String args[])
   {
     System.out.println(sqrt(9.0)); // STATIC METHOD 
     System.out.println(PI);        // STATIC VARIABLE(FIELD)
   } 
}