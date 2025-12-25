class MyThread extends Thread 
{ 
  
    public void run()        
    {
		for(int i=1;i<=5;i++)  // guess how much sleep time??
	    {  // dont forget BRACES to include sleep time

			System.out.println(i+": Child Thread is LAZY..");
            try 
	        {
		      Thread.sleep(2000); // 1000=1 second  
			 // currentThread().interrupt();
	        }
            catch(InterruptedException ie)
	        {
				System.out.println("Child Thread got interrupted..");
            
	        }
		}// dont forget BRACES to include sleep time
		
			
	}
}
class Main
{
    public static void main(String args[ ]) throws InterruptedException // correct
    {
	    MyThread  t=new MyThread(); 
		          t.start();
	              t.interrupt(); // will execute when enter to child sleeps
		
	      System.out.println("Main Thread exit");
    }
}
  