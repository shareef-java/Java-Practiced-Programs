// Need to TEST both integee types and double type values are equal or NOT??

class Number 
{
	void equalityTest(int a,int b) // datatypes was HARDCODED
	{
		if(a==b)
			System.out.println("both are equal");
		else
		    System.out.println("both are NOT equal");	
	}
	void equalityTest(double a,double b) // datatypes was HARDCODED
	{
		if(a==b)
			System.out.println("both are equal");
		else
		    System.out.println("both are NOT equal");	
	}
	
}
class Main
{
	public static void main(String[] s)
	{
		Number iNums=new Number();
		       iNums.equalityTest(2,3);
				
		Number dNums=new Number();
		       dNums.equalityTest(2.5d,2.5d);
	}
}
		