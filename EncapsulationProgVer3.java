class Student   // designer : better :  Encapsulated class
{
	private int    rno;
    private double fee;  // fields
	                     //   +
						 // methods
						 
	void storeData(int r,double f) // not a constructor , its a method
	{
		rno=r;
		fee=f;
	}
	void showData()
	{
		System.out.println(rno + "   " + fee);
	}	
	
}

class EncapsulationProgVer3  // user
{
	public static void main(String args[])
	{
		// Classname->Student, methodNames-> storeData() with arguments int,double
		// for rollnumber and fee
		// and showData()  are given as DOC
		Student s1=new Student(); 
		        // with the details user calls methods to operate 

			s1.storeData(2,23000.0);  // abstraction for use: dont know the logic
			s1.showData();       // abstraction for use: dont know the logic
		 
	}
	
}