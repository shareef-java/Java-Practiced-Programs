// instead of adding more after reaching capacity use constructor with initial capacity??
// JCFP01HashSetDemoVer3Capacity.java
import java.util.HashSet;  
class Main
{
    public static void main(String[] args)
    {
		HashSet  hS=new HashSet();// default capacity 16 and load factor=12
		
		System.out.println("Initial size    : " + hS.size());
		//System.out.println("Initial capacity: " + hS.capacity());
			
		for(int i=1;i<=12;i++)   // capacity=16 only now
		   hS.add(i);
		System.out.println(hS);   
		hS.add(13); // NOW capacity becomes double..32   
		System.out.println(hS);
		System.out.println("Current size    : " + hS.size());
			
		}
}     // scroll DOWN










/*
*/

