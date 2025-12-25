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
	           t.run();  // can we call run() method??(YES: but child thread will not work
	  for(int i=1;i<=10;i++)
            System.out.println("Main Thread");
    
	}
}
  