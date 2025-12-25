//COMPILE : NestedClassescAnonymousInnerClassVer1
//RUN     : OuterClass
// normal usage of abstarct class's method or it can be interface
abstract class Student
{  
   abstract void think();  // should not have a body
}  
class NamedClass extends Student                      // becomes Names less in the next version (Anonymous class)
{
	// this must contain Body for the above abstarct method (overriding)
	      void think() //  no need of public bcz it is not an interface
	           {
		        System.out.println(" Think Logically....");
	           }
}
class OuterClass
{  
  public static void main(String args[])
  {  
                   //Student studRef=new Student(); // can not create an object
		NamedClass objRef=new NamedClass(); ( semicoln neede HERE // obj created)
		           objRef.think();
  }  
}    





