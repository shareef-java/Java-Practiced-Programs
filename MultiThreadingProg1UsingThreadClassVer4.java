class MyThread extends Thread 
{   
    // we r not overriding Thread class's run() method
	// NOT compulsary bcz it is not an abstarct method
	
	// so public void run() empty method inherited and executed
}
class Main
{
    public static void main(String args[ ]) 
    {
      MyThread t=new MyThread();
	           t.start();   // invoked Thread class's run() method
	  for(int i=1;i<=10;i++)
            System.out.println("Main Thread");
    
	}
}
//NOTE: in the above program number of threads are : 2 