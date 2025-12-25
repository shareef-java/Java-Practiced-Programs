class MyClass 
{ 
    static synchronized  void show(String name) // class level lock       
    {
		for(int i=1;i<=5;i++)  
	    {   
		 System.out.print("Hello : Mr.");
            try 
	        {
		      Thread.sleep(1000); // 1 second 
	        }
            catch(InterruptedException ie)
	        {
				System.out.println("Child Thread got interrupted..");
            }
		System.out.println(name);
    	}
	}
}
class MyThread extends Thread
{
	    MyClass mc;
	    String  name;
	            MyThread( MyClass mc,String name)
			    {
				  this.mc=mc;
				  this.name=name;
			    }
    public void run()
	{
		mc.show(name);
	}
}
			
			
class Main
{
    public static void main(String args[ ]) throws InterruptedException // correct
    {
	    MyClass  mc1=new MyClass(); 
		MyClass  mc2=new MyClass(); 
		
		MyThread  t1=new MyThread(mc1,"James Gosling");
	    MyThread  t2=new MyThread(mc2,"Bill Joy");
	   // MyThread  t3=new MyThread(mc,"Patrick Naughton");
	              t1.start(); // 3 threads are trying to accessing object's method
				  t2.start(); // but synchronized method
				  //t3.start(); // so let us check
				  
	      System.out.println("Main Thread exit");
    }
}
  