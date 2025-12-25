class A // extends Object (Always imagine this) 
{
	// NOT an empty
   // all the methos of Object class are inherited/available HERE
   // can we define our own toString() method?? ANS: YES
   
}
class ObjectClassOfJavaVer4
{
	public static void main(String[] args)
	{
	 A aObj=new A();
       System.out.println("aObj reference    :" + aObj); 
	   System.out.println("toString() output :" + aObj.toString());               
	}
}
