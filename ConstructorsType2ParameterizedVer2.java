class Student
{
	int    rno; // NO values given by programmer HERE
	double fee; // NO values given by programmer HERE
		
	void    showData() // method with user-defined Name
			{
	         System.out.println(rno+"   "+fee);
			}
	           
	        Student(int rno, double fee )  // arguments in constructor
	        {
		       rno=rno;
		       fee=fee;
	
	        }
 
}
class ConstructorsType2ParameterizedVer2
{
	public static void main(String[] args)
	{
	    Student hemanth=new Student(1,25000.0); // constructor(default) called HERE
		        hemanth.showData();
		Student mallik=new Student(2,23000.0);  // constructor(default) called HERE
		        mallik.showData();		
		 
	}
}



