// Using Object class's array can we store Employee objects also as a collection in an Array???
// the answer is YES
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
		 Object[] objArr=new Object[10000];
		           objArr[0]=new Student(); // 1st object of Student is created
		           objArr[1]=new Student(); // 2nd object of Student and so on...possible
	      System.out.println("2 Student objects created...and such you can 1000 or 10000 etc YOU CAN");      
	               objArr[2]=new Employee();// 1st object of Employee is created
		           objArr[3]=new Employee(); // 2nd object of Employee and so on...possible
	      System.out.println("2  Employee objects are also created...and such you can 1000 or 10000 etc YOU CAN");      
	               
	}
}