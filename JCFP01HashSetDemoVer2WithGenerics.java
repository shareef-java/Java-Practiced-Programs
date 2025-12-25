// Demonstrate HashSet.
import java.util.*;
class Main 
{
	public static void main(String args[]) 
	{
	   // Create a hashset with GENERICS
		HashSet<String> hs = new HashSet<>();// '<>' called diamond operator from Java 7
						hs.add("B");
						hs.add("A");
						hs.add("D");
						//hs.add('E');  // character, NOT a string
		System.out.println(hs);  // can't know preserved order
	}
}