// TEST and RETURN both integer types and double type values are equal or NOT?? from a METHOD

class Number<T> 
{
	// wrapper classes auto-Boxing introduced only for generics concept see below
	// here a,b becomes objectes(references) as Auto-Boxing		
	boolean equalityTest(T a,T b) // but substitute only class types T type parameters
	{
		
		return a==b; // Here auto-UnBoxing done so objects are not compared
			
	}
	// without below DUPLICATION of method & code
	/*
	
	boolean equalityTest(double a,double b)
	{
		return a==b;
    }
	*/
	
}
class Main
{
	public static void main(String[] s)
	{
		Number<Integer>  iNums=new Number<Integer>(); // ParameterizedType bcz TYPE as Parameter
		boolean rv=iNums.equalityTest(2,3);// primitive type values
		        System.out.println(rv);
				
		Number<Double>  dNums=new Number<Double>();
		       System.out.println(dNums.equalityTest(2.5d,2.5d));
			   
		Number<Float>  fNums=new Number<Float>();
		       System.out.println(fNums.equalityTest(2F,2.5F));
		
	}
}
		// TYPE ERASURE : erases generic type and specifies bounded type at compilation itself