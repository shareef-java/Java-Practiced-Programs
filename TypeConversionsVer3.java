class TypeConversionsVer3   
{
	public static void main(String args[])
	{
		float x1=-1.4e-045F,x2=3.4e+038F; // converts 'double' Literal  to float type 
		           //automatically(when you use 'F' or 'f'
		           
		System.out.println(x1+  "   "+x2);
		
		float y1=-1.4e-046F,y2=3.4e+039F; // can not convert 'double' Literal  to float
		                          // because Range exceeds
		System.out.println(y1+  "   "+y2);
	}
	
}