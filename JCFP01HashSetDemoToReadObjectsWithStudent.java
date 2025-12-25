// Demonstrate HashSet.
import java.util.*;
class Student extends Object
{
	byte  rno;
	float fee;
	Student(byte r,float f)
	{
		rno=r;
		fee=f;
	}
    public String toString()// overriding Object class's toString() method
         {
           return "RNO="+rno+"   "+"Fee="+fee;	// becomes String  
        }	
}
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
		Student st=new Student((byte)1,30000.0F);				
						hs.add(st); // st ref(object) need to be added
		     System.out.println(hs);  // can't know preserved order
						
			for(Object rv : hs)
				System.out.println(rv);
			 
	}
}