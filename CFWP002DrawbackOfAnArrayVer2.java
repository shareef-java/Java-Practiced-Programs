// can we store Employee objects also as a collection in an Array???
class Student
{
	
}
class Employee
{
}
class Main
{
	public static void main(String[] args)
	{
		 Student[] st=new Student[1000];
		           st[0]=new Student(); // 1st object is created
		           st[1]=new Student(); // 2nd object and so on...possible
	      System.out.println("2 Student objects created...and such you can 1000 or 10000 etc YOU CAN");      
	               st[2]=new Employee();
	}
}