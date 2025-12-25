// check to create different type objects and null allowed or NOT
// at compilation you will get warnings from Java 1,55 onwards ..
// because Generics are implemented but we are not using GENERICS, so
import java.util.Vector;
class Main 
{
	public static void main(String[] args)
	{
		Vector	vObj=new Vector(); //default capacity=10
		// HETEROGENOUS elements/objects GIVEN here...  			
					vObj.add(1); 
					vObj.add(23.456); // heterogenous objects allowed??
					vObj.add(1);      // duplicates accepted or NOT??
					vObj.add(23.456F);
					vObj.add("Vector is a class");
					vObj.add(true);
					vObj.add(null);  // null insertion possible or NOT??
					
		System.out.println("vObj :" + vObj);    // check insertion order preserved??
	    // warnings with NOTE: occurs at compile time-observe
		// toString() method of Object class is by default called when PRINT??
	}
}








