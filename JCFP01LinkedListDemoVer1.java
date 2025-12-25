// to Verify capacity and size
import java.util.LinkedList;  
class Main
{
    public static void main(String[] args)
    {
		LinkedList lL=new LinkedList(); // default nill
		System.out.println(lL);
		//System.out.println("capacity="+lL.capacity());
		System.out.println("size="+lL.size());
		
		for(int i=10;i<=50;i=i+10)
				lL.add(i); //<---method of Collection
		System.out.println(lL);
		System.out.println("size="+lL.size()); //existing 5
		
		// After adding adding ONE more element
		//System.out.println("Value at index 5"+lL.elementAt(5));// tried at index '5'
                lL.add(5,60);//<---method of List (at index '5' adding 60 element)
		System.out.println(lL);
		System.out.println("size="+lL.size()); //existing 5 + new 1
		// added a String heterogenous object
		  lL.add(" Added Extra one object");
		System.out.println(lL);
		System.out.println("size    ="+lL.size());
		
	}
}







