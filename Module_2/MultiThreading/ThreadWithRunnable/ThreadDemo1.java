package ThreadWithRunnable;

public class ThreadDemo1 implements Runnable  {
	
	@Override
	public void run() {
		System.out.println("Running");
	}
	
	public static void main(String[] args) {
		ThreadDemo1 t = new ThreadDemo1() ;
		Thread t1 = new Thread(t) ;
		t1.start(); 
	}
}
