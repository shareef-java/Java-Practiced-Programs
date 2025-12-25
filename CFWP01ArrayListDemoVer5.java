
// test CAPACITY  after reaching max capacity
import java.util.List;
import java.util.ArrayList;  
class Main
{
    public static void main(String[] args)
    {
		List  aL=new ArrayList();
		
		System.out.println("Initial size    : " + aL.size());
		//System.out.println("Initial capacity: " + aL.capacity());
			
		for(int i=1;i<=10;i++)   // check with 11 , 20 and 21 also 40,41
		   aL.add(i);
		System.out.println("Current size    : " + aL.size());
		//System.out.println("New capacity    : " + aL.capacity());	
		// instead of adding more after reaching capacity use constructor 
		//with initial capacity??
	}
}     // scroll DOWN










/*
ArrayList a=new ArrayList();
  Creates an empty ArrayList object with default initial capacity 10 
  once ArrayList reaches its max capacity then a new ArrayList object 
  will be created with
   " New capacity=(current capacity*3/2)+1 "
   
*/

