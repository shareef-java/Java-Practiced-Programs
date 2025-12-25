class Student   // designer : The Best :  Encapsulated class
{
	private int    rno;
    private double fee;  // fields
	                     //   +
						 // methods
						 
	public          Student(int r,double f) //  constructor , its NOT a method
	                {
		             rno=r;  // bad usage without setter method for rno field
		             fee=f;  // bad usage without setter method for fee field
	                }
	public  void    showData()
	                {
		              System.out.println(rno + "   " + fee);
	                }	
	
}

class EncapsulationProgVer4  // user
{
	public static void main(String args[])
	{
		// Classname->Student, methodNames-> storeData() with arguments int,double
		// for rollnumber and fee
		// and showData()  are given as DOC
		Student s1=new Student(1,25000.0); 
		        s1.showData();       // abstraction for use: dont know the logic
		 
	}
	
}