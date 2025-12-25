// By default it is NOT synchronized
// to make ArrayList object synchronized use utility class ..
// i.e., Collections class's method synchronizedList()

import java.util.*;
class Main
{
	public static void main(String args[]) 
	{
		ArraList aLObj = new ArrayList();
		List sL=Collections.synchronizedList(aLObj); // (sL becomes Synchronized)
						}
}

