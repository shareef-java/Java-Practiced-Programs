class MyClass 
{ 
  
    void show(String name)        
    {
		for(int i=1;i<=5;i++)  // guess how much sleep time??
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
	    MyClass  mc=new MyClass(); 
		MyThread  t1=new MyThread(mc,"James Gosling");
	              t1.start(); // NOT only 1 thread but..
		MyThread  t2=new MyThread(mc,"Bill Joy");
	              t2.start(); // ANOTHER thread also accessing object's method, so synchonized is not required
		//MyThread  t3=new MyThread(mc,"Patrick Naughton");
	              //t3.start(); // 3rd thread also accessing object's method, so synchonized is not required
		
	      System.out.println("Main Thread exit");
    }
}
  