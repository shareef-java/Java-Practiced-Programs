
// instead of adding vector LIST to this ArraList
import java.util.ArrayList;  
import java.util.Vector;
class Main
{
    public static void main(String[] args)
    {
		Vector v=new Vector(); // creating vector first
		       v.add("vector's object");
			   v.add('v');
			   v.add("V");
		
		ArrayList  aL=new ArrayList(v); // NOW adding vector's List to ArrayList
		System.out.println("size         :" + aL.size());
		//System.out.println("capacity     :" + aL.capacity());
	    System.out.println("ArrayList aL :" + aL);
		
		}
}     // scroll DOWN










/*
ArrayList a=new ArrayList();
  Creates an empty ArrayList object with default initial capacity 10 
  once ArrayList reaches its max capacity then a new ArrayList object 
  will be created with
   " New capacity=(current capacity*3/2)+1 "
   
*/

