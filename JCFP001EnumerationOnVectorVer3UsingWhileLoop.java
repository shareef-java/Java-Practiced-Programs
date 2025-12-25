// since Vector is a Legacy class we can use Enumeration Legacy Interface on ot 
//to read each object one by one usig a LOOP

/*
import java.util.Vector;
import java,util.Enumeration;
*/

import java.util.*;
class Main
{
   public static void main(String[] args)
   {
      Vector vObj=new Vector();  
        vObj.addElement(10); 
        vObj.addElement(9.99);
        vObj.addElement("Java");
 
      System.out.println("Vector Collection vObj (OBJECT's individual objects):-");
      Enumeration enuRef=vObj.elements();  // returns VECTOR Collection OBJECT's  oblects
      while(enuRef.hasMoreElements())
                 System.out.println( enuRef.nextElement());      
       
  }
}