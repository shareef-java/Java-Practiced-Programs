// PREVENT THREAD EXECUTION
class MyThread extends Thread 
{ 
  
    public void run()        
    {
		for(int i=1;i<=5;i++)  // guess how much sleep time??
	    {
			System.out.println(i+": Child Thread");
            try 
	        {
		      Thread.sleep(5000); // 5 seconds 
	        }
            catch(InterruptedException ie)
	        {
	        }
		}
			
	}
}
class Main
{
    public static void main(String args[ ]) throws InterruptedException // correct
    {
	    MyThread  t=new MyThread(); 
		          t.start();
	              //t.join(); // NOW BOTH executes simultaneously can not  predict output			  
		for(int i=1;i<=5;i++)
	    System.out.println(i+": Main Thread");
    }
}
  