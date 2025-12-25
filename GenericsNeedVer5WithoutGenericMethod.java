// TEST and RETURN both integer types and double type values are equal or NOT?? from a METHOD

class Number 
{
	boolean equalityTest(int a,int b)
	{
		if(a==b)
			return true;
		else
		    return false;	
	}
	boolean equalityTest(double a,double b)
	{
		if(a==b)
			return true;
		else
		    return false;	
	}
	
}
class Main
{
	public static void main(String[] s)
	{
		Number  iNums=new Number();
		boolean rv=iNums.equalityTest(2,3);
		        System.out.println(rv);
				
		Number dNums=new Number();
		       System.out.println(dNums.equalityTest(2.5d,2.5d));
			   
		
	}
}
		