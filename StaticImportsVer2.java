// NO NEED of importing java.lang.*
// ofcourse you can write as follows
import java.lang.Math;
class StaticImportsVer2 
{
   public static void main(String args[])
   {
     System.out.println(Math.sqrt(9));  // part of java.lang available
     System.out.println(Math.PI);         // part of java.lang available
   }
}