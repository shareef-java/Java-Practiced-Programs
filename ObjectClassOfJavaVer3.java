class A // extends Object (supermost Parent of any class)
{
	
	// bcz this class inherited "toString()" method of it's Parent class  
	// it is Object class of java.lang (default added package)


}
class ObjectClassOfJavaVer3
{
	public static void main(String[] args)
	{
	 A aObj=new A();
       System.out.println("aObj reference    :" + aObj); 
	   System.out.println("toString() output :" + aObj.toString());               
	}
}
