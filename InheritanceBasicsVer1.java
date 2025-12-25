class Person  // super class
{
	String name; // this field is inherited
	
}

class Student extends Person   // Student is a sub class
{
	int    rno;
	            // assume name field is inherited HERE
	
	void showDetails()
	{
		System.out.println("Roll number="+rno);
		System.out.println("Name       ="+name);
	}
}
	
class InheritanceBasicsVer1 
{
	public static void main(String args[])
	{
		Student s1=new Student();
		        s1.showDetails();
		   
	}
}