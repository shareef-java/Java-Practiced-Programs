class TypeConversionsVer2   
{
	public static void main(String args[])
	{
		short x1=-32768,x2=32767; // converts 'int' Literal '32767' to short type automatically
		                        // and internally known as Automatic Type conversion
		System.out.println(x1+  "   "+x2);
		
		short y1=-32769,y2=32768; // can not convert 'int' Literal '32768' to short
		                          // because Range exceeds
		System.out.println(y1+  "   "+y2);
	}
	
}