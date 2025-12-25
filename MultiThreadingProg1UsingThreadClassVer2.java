class MyThread extends Thread 
{   
    public void run()   //  Java's Thread class's run() is overriddden    
    {   
        for(int i=1;i<=10;i++)
            System.out.println("Child Thread");
    }
}
class Main
{
    public static void main(String args[ ]) 
    {
      MyThread t=new MyThread();
	           t.start();  // indirectly calls run() method of Thread class
	  for(int i=1;i<=10;i++)
            System.out.println("Main Thread");
    
	}
}
  