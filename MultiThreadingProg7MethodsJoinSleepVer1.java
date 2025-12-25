// PREVENT THREAD EXECUTION
class MyThread extends Thread 
{ 
  
    public void run()        
    {
		for(int i=1;i<=5;i++)
	    {    System.out.println(i+": Child Thread");
          try
	      {
		    Thread.sleep(2000); // 2 seconds 
	      }
          catch(InterruptedException ie)
	      {
	      }
		}
	}
}
class Main
{
    public static void main(String args[ ]) // correct or ??
    {
	    MyThread  t=new MyThread(); 
		          t.start();
	              t.join(); // waits until 't' completes (5 X 5 = 25 seconds it waits			  
		for(int i=1;i<=5;i++)
	      System.out.println(i+": Main Thread");
    }
}
  