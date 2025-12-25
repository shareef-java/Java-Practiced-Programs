import java.util.*;

class Main
{
   public static void main(String[] args)
   {
      Vector vObj=new Vector();  
        vObj.addElement(10); 
        vObj.addElement(9.99);
        vObj.addElement("Java");
 
      System.out.println("Vector's objects(elements)..");
      System.out.println("Thru Enhanced For LOOP:-");
       
	   for( Object vEachObj :  vObj ) // introduced in Java 1.5
                 System.out.println( vEachObj);      
       
  }
}