class MyThread extends Thread
{
	
}

class Main
{
    public static void main(String args[ ])// what happens???
    {
	  System.out.println("Is main Thread Daemon? : "+Thread.currentThread().isDaemon()); //main Thread???
	  //Thread.currentThread().setDaemon(true); //IllegalStateException
	  // /*
      MyThread t=new MyThread();
	  System.out.println("Is Child Thread Daemon? : "+t.isDaemon()); // Child Thread???
	  // if Parent is Daemon automatically Child Thread becomes daemon
	  t.setDaemon(true);
	  System.out.println("NOW is the Child Thread Daemon? : "+t.isDaemon()); // Child Thread???
	  // */
    }
}
  