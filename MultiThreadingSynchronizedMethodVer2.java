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
		MyThread  t=new MyThread(mc,"James Gosling");
	              t.start(); // only 1 thread accessing object's methos , so synchonized is not required
		
	      System.out.println("Main Thread exit");
    }
}
  