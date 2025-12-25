// check to create different type objects and null allowed or NOT
// at compilation you will get warnings from Java 1,55 onwards ..
// because Generics are implemented but we are not using GENERICS, so
import java.util.LinkedList;
class Main 
{
	public static void main(String[] args)
	{
		LinkedList	lL=new LinkedList(); //default capacity=NIL
		// HETEROGENOUS elements/objects GIVEN here...  			
					lL.add(1); 
					lL.add(23.456); // heterogenous objects allowed??
					lL.add(1);      // duplicates accepted or NOT??
					lL.add(23.456F);
					lL.add("ArrayList is a class");
					lL.add(true);
					lL.add(null);  // null insertion possible or NOT??
					
		System.out.println("Linked List Collection OBJECT :" + lL); // check insertion order preserved??
	    // warnings with NOTE: occurs at compile time-observe
		// toString() method of Object class is by default called when PRINT??
	}
}








