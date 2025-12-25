class MyThread extends Thread 
{  // assume start() method available HERE after Inheritance
    void run()   // our own run() method but not Java's Thread class's run()     
    {  // we thought we are overriding that run() method BUT NOT..
        for(int i=1;i<=5;i++)
            System.out.println("Child Thread");
    }
}
class Main
{
    public static void main(String args[ ]) 
    {
      MyThread t=new MyThread();
	           t.start();  // indirectly calls run() method of Thread class
	  for(int i=1;i<=5;i++)
            System.out.println("Main Thread");
    
	}
}
  