class Student   
{
	       int    rNo;
	       String name;
	public String toString() // overriding & must return a string
	       {
		     return rNo+"  "+name;
          
		  }
}
class ObjectClassOfJavaVer6
{
	public static void main(String[] args)
	{
	 Student st1=new Student();
	    System.out.println("st1 object's            output :" + st1); 
		String s=st1.toString();
		System.out.println("st1 object's            output :"+s);
        // or 
		System.out.println("st1 object's toString() output :" + st1.toString());               
	}
}
 