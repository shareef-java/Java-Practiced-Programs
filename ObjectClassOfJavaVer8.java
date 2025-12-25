class Student   
{
	       int    rNo;
	       String name;
		   
	Student(int rNo,String name){
		
	    this.rNo=rNo;
        this.name=name;
			 System.out.println("rno :"+rNo);
			 System.out.println("Name   :"+name);
		
		
	}			   	   
	public String toString() // overriding to get Advantage without method to display fields
	       {
		     return "Roll no:"+rNo+"\nName :"+name;
           }
		  // NP NEED to write such following method to get output
		  /* void showData()
		   {
			 System.out.println("Roll No:"+rNo);
			 System.out.println("Name   :"+name);
           }
		   */
}
class ObjectClassOfJavaVer8
{
	public static void main(String[] args)
	{
	 Student st1=new Student(02,"bharath");
	 System.out.println(st1); 
	         //st1.showData();// no need of call	              
	}
}
 