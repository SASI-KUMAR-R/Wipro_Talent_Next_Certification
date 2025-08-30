package DelayMs;

public class ThreadDelay implements Runnable {
	
	@Override
	public void run() 
	{
		for(int i=0; i<=10 ;i++)
		{
			System.out.println("Thread Runnind -> " + i );
			if(i == 5) 
			{
				try 
				{
					Thread.sleep(5000);
				}
				catch (InterruptedException e) 
				{
					System.out.println("Error -> " + e);
				}
			}
		}
	}
	
	public static void main(String[] args) {
		ThreadDelay td = new ThreadDelay() ;
		Thread t = new Thread(td);
		t.start();
	}
}
