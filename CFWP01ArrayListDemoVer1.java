 // check to create different type objects and null allowed or NOT
 //CFWP01ArrayListDemoVer1.java
import java.util.*;
class Main 
{
	public static void main(String[] args)
	{
		ArrayList	aLObj=new ArrayList(); //default capacity=10
					
					aLObj.add(1);
					aLObj.add(23.456); // heterogenous objects allowed?? (double type)
					aLObj.add(1);      // duplicates accepted??
					aLObj.add(23.456F);
					aLObj.add("ArrayList is a class");// String type
					aLObj.add(true);
					aLObj.add(null);  // check null insertion possible??
					
		System.out.println(aLObj);    // check insertion order preserved??
	}
}