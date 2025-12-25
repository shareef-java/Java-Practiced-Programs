class Student
{
	int    rno; // NO values given by programmer HERE
	double fee; // NO values given by programmer HERE
		
	void    showData() // method with user-defined Name
			{
	         System.out.println(rno+"   "+fee);
			}
	           
	        Student() // method with ClassName (known as constructor)
	        {
		       rno=1;
		       fee=25000.0;
	
	        }

			
	
	// Java DOES NOT defines a defualt constructor HERE  
	// bCZ PROGRAMMER has written 
	
}
class ConstructorsType1DefaultVer2
{
	public static void main(String[] args)
	{
	    Student hemanth=new Student(); // constructor(default) called HERE
		        hemanth.showData();
		 
	}
}



