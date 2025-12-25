// since Vector is a Legacy class we can use Enumeration Legacy Interface on ot 
//to read each object one by one

import java.util.Vector; 
import java.util.Enumeration;  
class Main
{
    public static void main(String[] args)
    {
		Vector vectorObj=new Vector(); // default 10
		       
				   vectorObj.add(1); 
	               vectorObj.add(1.2);
				   vectorObj.add("hi Bro");
	System.out.println("Thru vectorObj in O/P statement (default in Java Collecections) :"+vectorObj);
	  // programmer access objects from collection object
	System.out.println("Thru Enumeration Interface applying on Vector Collection object:-");
	    
		Enumeration enuRef=vectorObj.elements();
		            System.out.println(enuRef.hasMoreElements());
					System.out.println(enuRef.nextElement());     // 1st element object
					
					System.out.println(enuRef.hasMoreElements());
					System.out.println(enuRef.nextElement());     // 2nd element object
					
					System.out.println(enuRef.hasMoreElements()); // 3rd element object
					System.out.println(enuRef.nextElement());
					
					System.out.println(enuRef.hasMoreElements()); 
					System.out.println(enuRef.nextElement());   // trying to get 4th element object??					
	}
}







