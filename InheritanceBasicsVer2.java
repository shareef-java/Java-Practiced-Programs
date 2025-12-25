class Person  // super class
{
	String name; // this field is inherited
	
}

class Student extends Person   // Student is a sub class
{
	int    rno;
	            // assume name field is inherited HERE
	
	    Student(int r,String n)
		{
			rno=r;
			name=n;
		}
	
	
	void showDetails()
	{
		System.out.println("Roll number="+rno);
		System.out.println("Name       ="+name);
	}  
}
	
class InheritanceBasicsVer2 
{
	public static void main(String args[])
	{
		Student s1=new Student(1,"kamal");  // object created for sub class
		        s1.showDetails();
		   
	}
}