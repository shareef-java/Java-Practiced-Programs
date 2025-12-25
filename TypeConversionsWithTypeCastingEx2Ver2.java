class TypeConversionsWithTypeCastingEx2Ver2   
{
	public static void main(String args[])
	{
		short a=1,b=2; // '1' and '2' literals are 'int' type(4 bytes)  
		//short c=(short) a + (short) b   ;  // still ERROR
		// SO YOU HAVE TO cast on the whole expression
		short c=(short) ( a +  b)   ;
		System.out.println("c="+c);
	}
	
}