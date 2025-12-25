// NO NEED of importing java.lang.*
class StaticImportsVer1 
{
   public static void main(String args[])
   {
	   // actually PI and sqrt() are static in Math class
     System.out.println(sqrt(3));  // No objectName(non-static) or classname(static)
     System.out.println(PI);// No objectName(non-static) or classname(static)
   }
}