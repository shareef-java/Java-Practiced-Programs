
// test CAPACITY  after reaching max capacity
import java.util.ArrayList;  
class Main
{
    public static void main(String[] args)
    {
		ArrayList  aL=new ArrayList();// default capacity designed=10
		
		System.out.println("Initial size    : " + aL.size());
		System.out.println("Initial capacity: " + aL.capacity());// will it work???
			
		
	}
}     // scroll DOWN










/*
ArrayList a=new ArrayList();
  Creates an empty ArrayList object with default initial capacity 10 
  once ArrayList reaches its max capacity then a new ArrayList object 
  will be created with
   " New capacity=(current capacity*3/2)+1 "
   
*/

