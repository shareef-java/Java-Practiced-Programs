// Demonstrate HashSet.
import java.util.*;
class Main 
{
	public static void main(String args[]) 
	{
	   // Create a hashset with GENERICS
		HashSet hs = new HashSet(); 
						hs.add("B");
						hs.add("A");
						hs.add("D");
						hs.add('E');  // HETEROGENOUS SO,character, NOT a string
						hs.add(25);
		     System.out.println(hs);  // can't know preserved order
			// Enumeration, ListIterator interfaces are NOT allowed
			Iterator ite=hs.iterator(); // link both
			while(ite.hasNext())
				System.out.println(ite.next());
			// Traditional for LOOP not possible bcz NO array INDEX
            // only other possibility is ENHANCED for LOOP			
			for(Object rv : hs)
				System.out.println(rv);
			 
	}
}