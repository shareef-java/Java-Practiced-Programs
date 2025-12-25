class MyThread extends Thread 
{ 
  
  
  
}
class Main
{
    public static void main(String args[ ]) 
    {
	    System.out.println(Thread.currentThread().getName());
        
		MyThread ct=new MyThread();
		System.out.println(ct.getName());
        MyThread ct2=new MyThread();
		System.out.println(ct2.getName());
		
		
		Thread.currentThread().setName("Bharath");
        System.out.println(Thread.currentThread().getName());
        
		
        
	}
}
  