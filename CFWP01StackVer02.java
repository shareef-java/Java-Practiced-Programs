import java.util.*;     //Stack class and Enumeration interface imported
class Main
{
   public static void main(String[] args)
   {
      Stack stObj=new Stack();
      
            stObj.push(10);
            stObj.push(9.99);
            stObj.push("Java");
      System.out.println(stObj);
	  
	  Enumeration enu=stObj.elements(); // we can use Legacy CURSOR on Legacy Stack
	              while(enu.hasMoreElements())
                      System.out.println(enu.nextElement()); // prints each in separate LINE

				  
    }
}   