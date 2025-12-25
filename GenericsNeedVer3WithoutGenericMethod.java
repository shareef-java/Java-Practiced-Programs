// TESTING two double type values are equal or NOT

class Number 
{
	void equalityTest(double a,double b)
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
		//Number iNums=new Number();
		       //iNums.equalityTest(2,3);
				
		Number dNums=new Number();
		       dNums.equalityTest(2.5d,2.5d);
	}
}
		