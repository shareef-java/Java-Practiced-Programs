class Student   // designer : worst design
{
	private int    rno;
    private double fee;
	
	
	
}

class EncapsulationProgVer2  // user
{
	public static void main(String args[])
	{
		// Classname->Student, field names(rno-> int and fee->double are given as DOC
		Student s1=new Student(); 
		         s1.rno=1;
                 s1.fee=25000.0;				 
		System.out.println(s1.rno+ "   "+s1.fee); 
		 
	}
	
}