// Automatically Java stores primitive value in object (like inside Box for security) 
// known as Auto-Boxing from Java 5 version
class WrapperClassesAutoBoxingVer1
{
	public static void main(String args[])
	{
		int v=6;
	    Integer iObj=v;	// without new and without constructor-> Initialization
	    System.out.println(iObj);		
	}
	
}