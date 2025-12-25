class Person  // independent class NOT super/parent class
{
	String name; // this field is inherited
	
	void storeData(String name)
	{
		this.name=name;
	
	}
	void displayData()
	{
		System.out.println("Name : "+name);
	}
	
}

class Student   // independent class
{
	int    rno;
	            // assume 'name' field is inherited HERE
	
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
                  // assume  storeDatais() method is also inherited HERE
	              // assume  displayData() method is also inherited HERE
}
	
class InheritanceProgramWithFieldsAndMethodsVer1 
{
	public static void main(String args[])
	{
		Student s1=new Student(1,"kamal");  // object created for sub class
		        s1.showDetails();
		        s1.storeData();
				s1.displayData();
	}
}