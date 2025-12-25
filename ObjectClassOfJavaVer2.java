class A // extends Object (supermost Parent of any class)
{
	
	// bcz this class inherited "toString()" method of it's Parent class  
	// it is Object class of java.lang (default added package)
}
class ObjectClassOfJavaVer2
{
	public static void main(String[] args)
	{
	 A aObj=new A();
       aObj.toString(); // surprisingly NOT an ERROR but not printing any info
	   System.out.println(aObj.toString());               
	}
}
