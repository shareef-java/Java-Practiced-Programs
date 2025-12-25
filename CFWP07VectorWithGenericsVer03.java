/*
* Demonstrate Generic Class

*/
import java.util.*;
class CFWP02LegacyClassVectorWithGenericsVer3
{
	public static void main(String args[]) 
	{
		Vector<String> vObj = new Vector<String>();
						vObj.addElement("1");
						vObj.addElement("2.3F");
						vObj.addElement("4.5");
						vObj.addElement("Java Lang");
		System.out.println("objects of Vector COLLECTION object : "+vObj);				
	}
}

