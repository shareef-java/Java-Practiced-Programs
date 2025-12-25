// check to create different type objects and null allowed or NOT
// at compilation you will get warnings from Java 1.5 onwards ..
// because Generics are implemented but we are not using GENERICS, so
import java.util.LinkedList;
class Main 
{
	public static void main(String[] args)
	{
		LinkedList	lL=new LinkedList(); //default capacity=NIL
		// Homogeneous elements/objects	 GIVEN..		
					lL.add(10); // check with all same type???
					lL.add(20); // heterogenous objects allowed??
					lL.add(30);      // duplicates accepted??
		// can we print object reference HERE? will you get hashcode() or NOT??			
		System.out.println("lL Collection OBJECT :" + lL);   
		// toString() method of Object class is by default called when PRINT??
		// check insertion order is preserved or NOT??
	    // warnings with NOTE: occurs at compile time-observe
		
	}
}








