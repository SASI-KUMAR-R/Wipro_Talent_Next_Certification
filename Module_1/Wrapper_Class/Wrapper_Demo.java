
public class Wrapper_Demo 
{
	void m1(Long x)
	{
		System.out.println("Inside Long");
	}
	
	void m1(Double x)
	{
		System.out.println("Inside Double");
	}

	public static void main(String[] args) 
	{
		Wrapper_Demo w = new Wrapper_Demo() ;
		Long x = 4L ;
		w.m1(x);
	}

}
