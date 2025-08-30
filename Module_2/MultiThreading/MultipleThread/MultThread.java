package MultipleThread;

public class MultThread implements Runnable {
	
	@Override
	public void run() {
		for(int i=0;i<1000;i++)
		{
			System.out.println(Thread.currentThread().getName()+" Thread is running "+i);
		}
	}
	
	public static void main(String[] args) {
		
		MultThread m = new MultThread();
		Thread t1 = new Thread(m,"First");
		Thread t2 = new Thread(m,"Second");
		t1.start();
		t2.start();
		

	}

}
