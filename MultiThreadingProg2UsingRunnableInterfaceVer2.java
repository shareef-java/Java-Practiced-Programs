class MyRunnable implements Runnable 
{ 
   
	public void run()    // overriding method of Runnable Interface    
    {
        for(int i=1;i<=5;i++)
            System.out.println("Child Thread");
    }
}
class Main
{
    public static void main(String args[ ]) 
    {
     MyRunnable r=new MyRunnable(); 
	 Thread t=new Thread(r);// pass your class object as param to constructor
	        t.start();
	 for(int i=1;i<=5;i++)
            System.out.println("Main Thread");
    
	}
}
// NOTE here also number of threads:2  