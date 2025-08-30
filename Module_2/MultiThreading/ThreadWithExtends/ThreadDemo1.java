package ThreadWithExtends;

public class ThreadDemo1 extends Thread
{
	@Override
	public void run() 
	{
		System.out.println("thread is running");
	}
	
	public static void main(String[] args) 
	{
		ThreadDemo1 threadDemo = new ThreadDemo1() ;
		threadDemo.start();
	}

}
