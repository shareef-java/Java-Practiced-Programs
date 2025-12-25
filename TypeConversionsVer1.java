class TypeConversionsVer1   
{
	public static void main(String args[])
	{
		byte x1=-128,x2=127; // converts 'int' Literal '127' to byte type automatically
		                     // and internally known as Automatic Type conversion
		System.out.println(x1+  "   "+x2);
		byte y1=-129,y2=128; // can not covert 'int' Literal '128' to byte
		                     // because Range exceeds
		System.out.println(y1+  "   "+y2);
	}
	
}