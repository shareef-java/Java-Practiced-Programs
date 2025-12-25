class Student   
{
	int    rNo;
	String name;
	void  toString() // error bcz you are NOT overriding
	       {
		     System.out.println(rNo+"  "+name);
           }
}
class ObjectClassOfJavaVer5
{
	public static void main(String[] args)
	{
	 Student st1=new Student();
	    System.out.println("st1 object's            output :" + st1);          
        System.out.println("st1 object's toString() output :" + st1.toString());               
	}
}
