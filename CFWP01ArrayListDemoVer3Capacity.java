
// instead of adding more after reaching capacity use constructor with initial capacity??
import java.util.ArrayList;  
class Main
{
    public static void main(String[] args)
    {
		ArrayList  aL=new ArrayList();// default=10
		
		System.out.println("Initial size    : " + aL.size());
		//System.out.println("Initial capacity: " + aL.capacity());// is not available
			
		for(int i=1;i<=11;i++)   // check with 17,26
		   aL.add(i);
		System.out.println("Current size    : " + aL.size());
		//System.out.println("New capacity    : " + aL.capacity());	
		}
}     // scroll DOWN










/*
ArrayList a=new ArrayList();
  Creates an empty ArrayList object with default initial capacity 10 
  once ArrayList reaches its max capacity then a new ArrayList object 
  will be created with
   " New capacity=(current capacity*3/2)+1 "
  i.e., 10,16,25,33 and so on
									 
*/

