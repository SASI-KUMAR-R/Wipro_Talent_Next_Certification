package ControlThread;

public class DemoThread implements Runnable {
	String name ;
	Thread thread;
	
	public DemoThread(String threadName) {
		name = threadName ;
		thread = new Thread(this,name);
		System.out.println("New Thread " + thread);
		thread.start(); 
	}
	
	@Override
	public void run() {
		try {
			for(int i=5;i>=0;i--)
			{
				System.out.println("Child Thread " + i);
				Thread.sleep(1000);
			}
		} catch (InterruptedException e) {
			System.out.println(name + "Interrupted");
		}
		
	}
	
}
