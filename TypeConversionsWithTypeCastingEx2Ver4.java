class TypeConversionsWithTypeCastingEx2Ver4   
{
	public static void main(String args[])
	{
		int a=1,b=2; // '1' and '2' literals are 'int' type(4 bytes)  
 		int c= a +  b  ; // LHS 'c' is also 'int' type+> 4 bytes can accomodate 
		     //4 bytes 'int' result in it. so type casting is NOT necessary
		System.out.println("c="+c);
	}
	
}