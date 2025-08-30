package OddEvenDelay ;

class EvenThread extends Thread 
{
    public void run() 
    {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
    }
}

class OddThread extends Thread 
{
    public void run() 
    {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
    }
}

public class oddEven 
{
    public static void main(String[] args) 
    {
        EvenThread even = new EvenThread();
        OddThread odd = new OddThread();

        even.start(); // Start even thread
        try 
        {
            even.join(); // Wait for even thread to finish
        } 
        catch (InterruptedException e) 
        {
            System.out.println(e);
        }

        odd.start(); // Start odd thread after even finishes
    }
}
