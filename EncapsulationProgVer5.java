class Student   //  Encapsulated class
{
	private int    rno;
    private double fee; 
    private String name;	
	                      
						 
						 
	public          Student(int r,double f,String n) //  constructor , its NOT a method
	                {
		             rno=r;  // bad usage without setter method for rno field
		             fee=f;  // bad usage without setter method for fee field
	                 name=n;
					}
	public  void    showData()
	                {
		              System.out.println(rno + "   " + fee + "   "+ name);
	                }	
	
}

class EncapsulationProgVer5  // user
{
	public static void main(String args[])
	{
		 
		Student s1=new Student(1,25000.0,"Himesh Reddy"); 
		        s1.showData();       // abstraction for use: dont know the logic
		 
	}
	
}