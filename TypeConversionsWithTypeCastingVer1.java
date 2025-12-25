class TypeConversionsWithTypeCastingVer1   
{
	public static void main(String args[])
	{
		byte a=1,b=2,c=3;  // 'int' literals '1' and '2' automatically converts to byte type
		     c= a+b ; // '+' operation causes ERROR
		System.out.println("c="+c);
	}
	
}