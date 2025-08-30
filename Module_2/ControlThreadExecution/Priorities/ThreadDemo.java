package Priorities;

public class ThreadDemo implements Runnable {
	
	@Override
	public void run() 
	{
		for(int i=0; i<=100 ; i++)
		{
			System.out.println(Thread.currentThread().getName() + " Running " + i); 
		}
	}
	
	public static void main(String[] args) {
		ThreadDemo threadDemo = new ThreadDemo() ;
		Thread t1 = new Thread(threadDemo,"First") ;
		t1.setPriority(Thread.MAX_PRIORITY);
		Thread t2 = new Thread(threadDemo,"Second") ;
		t2.setPriority(Thread.MIN_PRIORITY);
		
		t1.start(); 
		t2.start();
	}
}
