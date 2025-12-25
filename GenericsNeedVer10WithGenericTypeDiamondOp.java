class Number<T> 
{	
	boolean equalityTest(T obj1,T obj2)
	{
		
		return obj1==obj2; // but auto-unboxing occrs and premitive values compared
			
	}
	
}
class Main
{
	public static void main(String[] s)
	{
				
		Number<Double> dNums=new Number<Double>(); // in Java9 <> works Diamond operator
		       System.out.println(dNums.equalityTest(2.5d,2.5d));
			   
		Number<Float> fNums=new Number<Float>();
		       System.out.println(fNums.equalityTest(2.3F,2.5F));
		
	}
}
// TYPE ERASURE : erases generic type and specifies bounded type at compilation itself