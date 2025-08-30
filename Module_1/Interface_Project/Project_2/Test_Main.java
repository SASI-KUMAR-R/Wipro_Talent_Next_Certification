package Project_2;

public class Test_Main
{

	public static void main(String[] args) 
	{
		Test t1 = (a,b,c) -> a + b + c ;
		Test t2 = (a,b,c) -> a * b * c ;
		
		int result1 = t1.myFunction(1, 2, 3) ;
		int result2 = t2.myFunction(1, 2, 3) ;
		
		System.out.println(result1 );
		System.out.println(result2 );
		
	}
}
