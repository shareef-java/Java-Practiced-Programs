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
       /*
	   for( Vector vEachObj :  vObj )
                 System.out.println( vEachObj); 
      */
	   
	    /*
	   for( Vector (Vector)vEachObj :  vObj )
                 System.out.println( vEachObj); 
        */			 
        // /*
	   for( Vector vEachObj : (Vector) vObj )
                 System.out.println( vEachObj);      
       // */
	   
  }
}