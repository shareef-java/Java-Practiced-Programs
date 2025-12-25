/*
* Demonstrate Generic Class

*/
import java.util.*;
class CFWP02LegacyClassVectorWithGenericsVer2
{
	public static void main(String args[]) 
	{
		Vector<Float> vObj = new Vector<Float>();
						vObj.addElement(1.2);
						vObj.addElement(3.4);
						vObj.addElement(5.6);
		System.out.println("objects of Vector COLLECTION object : "+vObj);				
	}
}

