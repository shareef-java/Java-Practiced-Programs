// since Vector is a Legacy class we can use Enumeration Legacy Interface on ot 
// to read each object one by one usig a LOOP


import java.util.Vector;
class Main
{
   public static void main(String[] args)
   {
      Vector vObj=new Vector();  
        vObj.addElement(10); 
        vObj.addElement(9.99);
        vObj.addElement("Java");
 
    System.out.println("Thru vObj in  o/p statement :" + vObj); //possible only in Collection
      System.out.println("Vector Collection vObj (OBJECT's individual objects):-");
         // we can feel like arrayIndex 
		 for(int i=0;i<=2;i++)
			 System.out.println(vObj.elementAt(i));
       
  }
}