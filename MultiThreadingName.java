class Shareef extends Thread
{
	public Shareef(String name)
	{
		super(name);
	}
   public void run()
   {
   for(int i=0;i<=5;i++)
   {
   System.out.println("hi"+">> "+Thread.currentThread().getName());
    try
		   {
			   Thread.sleep(8000);
	   }
	   catch(InterruptedException ie)
	   {
		   
	   }
   }
   System.out.println("hello"+">>"+Thread.currentThread().getName());
   }
   }
   class Bharath extends Thread
   {
	   public Bharath(String name)
	   {
		   super(name);
	   }
	   public void run()
	   {
	   int i=0;
	   while( i<=3)
	   {
		   System.out.println("hello Bharath"+">>"+Thread.currentThread().getName());
		   i++;
		   try
		   {
			   Thread.sleep(4000);
	   }
	   catch(InterruptedException ie)
	   {
		   System.out.println("interrupted");
	   }
	   System.out.println(Thread.currentThread().getName());
	   }
   }
   }   
 
   class Main
   {
   public static void main(String args[])throws InterruptedException 
   {
   Shareef s1=new Shareef("shareef's Thread");
   s1.start();
   Shareef s2=new Shareef("shafi's Thread");
   s2.start();
   Bharath b1=new Bharath("bharath's Thread");
   b1.start();
   b1.interrupt();
   System.out.println(Thread.currentThread().activeCount());
      System.out.println(Thread.currentThread().getName());

   }
   }
   