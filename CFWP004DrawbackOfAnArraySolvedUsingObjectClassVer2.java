// Using Object class's array can we store Employee objects also as a collection in an Array???
// the answer is YES
// we can also store Wrapper class objects to store primitive Literals???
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
		 Object[] objArr=new Object[10000];// test with 7??
		           objArr[0]=new Student(); 
		           objArr[1]=new Student(); 
	               objArr[2]=new Employee();
		           objArr[3]=new Employee(); 
	               objArr[4]=new Integer(1);
				   objArr[5]=new Float(1.5);
	    for(Object eachObject:objArr)
			System.out.println(eachObject);
	}
}
/* NOTE: 
1.but no pre-difined data stuctures implemented readily for arrays like sort() search() etc
2. only Homogeneous ex; here all are Object type only
3. fixed in size eg. at runtime u can not add 10001th element
so collections are introduced and recommended