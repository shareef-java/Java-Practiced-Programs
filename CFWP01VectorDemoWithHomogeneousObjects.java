// check to create different type objects and null allowed or NOT
// at compilation you will get warnings from Java 1.5 onwards ..
// because Generics are implemented but we are not using GENERICS, so
import java.util.Vector;
class Main 
{
	public static void main(String[] args)
	{
		Vector	vObj=new Vector(); //default capacity= 
		// Homogeneous elements/objects	 GIVEN..		
					vObj.add(10); // checkED with all same type OF ELEMENTS
					vObj.add(20); // heterogenous objects allowed??
					vObj.add(30);  // duplicates accepted??
					
		// can we print object reference HERE? will yoU get hashcode() or NOT??			
		System.out.println("vObj :" + vObj);   
		// toString() method of Object class is by default called when PRINT??
		// check insertion order is preserved or NOT??
	    // warnings with NOTE: occurs at compile time-observe
		
	}
}








