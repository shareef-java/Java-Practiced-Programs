class MyThread extends Thread 
{ 
  
    public void run()        
    {
	    System.out.println("Hi Bro : executed by "+Thread.currentThread().getName());
    }

}
class Main
{
    public static void main(String args[ ]) 
    {
	    System.out.println(Thread.currentThread().getName()); //<ref>.getName();
        
		MyThread t=new MyThread();
		         t.start();
		Thread.currentThread().setName("Bharath");
        System.out.println("Hi Dude: executed by "+Thread.currentThread().getName());
           
	}
}
  