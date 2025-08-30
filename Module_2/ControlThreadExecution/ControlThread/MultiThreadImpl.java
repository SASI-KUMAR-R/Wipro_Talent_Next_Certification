package ControlThread;

public class MultiThreadImpl {

	public static void main(String[] args) {
		
		DemoThread t1 = new DemoThread("One") ;
		DemoThread t2 = new DemoThread("two") ;
		DemoThread t3 = new DemoThread("Three") ;
		
		System.out.println("Thread One is Alive : "+ t1.thread.isAlive());
		System.out.println("Thread One is Alive : "+ t2.thread.isAlive());
		System.out.println("Thread One is Alive : "+ t3.thread.isAlive());
		
		try 
		{
			System.out.println("Waiting for Child Thread ");
			t1.thread.join();
			t2.thread.join();
			t3.thread.join();
		} 
		catch (InterruptedException e) 
		{
			System.out.println("Main Thread Interrupted");
		}
		
		System.out.println("Thread One is Alive : "+ t1.thread.isAlive());
		System.out.println("Thread One is Alive : "+ t2.thread.isAlive());
		System.out.println("Thread One is Alive : "+ t3.thread.isAlive());

	}

}
