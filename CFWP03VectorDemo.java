// to verify capacity and size
import java.util.Vector;  
class Main
{
    public static void main(String[] args)
    {
		Vector v=new Vector(); // default 10
		System.out.println(v);
		System.out.println("capacity="+v.capacity());
		System.out.println("size    ="+v.size());
		//System.out.println("value at 20 index"+v.elementAt(20));
        for(int i=1;i<=10;i++)
				v.add(i);
		System.out.println(v);
		System.out.println("capacity="+v.capacity());
		System.out.println("size    ="+v.size());
		// adding ONE more element
		  v.add(" Added Extra one object");
		System.out.println(v);
		System.out.println("capacity="+v.capacity());
		System.out.println("size    ="+v.size());
		
	}
}







