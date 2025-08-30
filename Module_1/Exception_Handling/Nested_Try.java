
public class Nested_Try {

	public static void main(String[] args) 
	{
		try 
		{
			try 
			{
				System.out.println("Arithmetic Operation");
				int b = 39 / 0 ; 
				System.out.println(b);
			} 
			catch (ArithmeticException e) 
			{
				System.out.println(e);
			}
			try {
				int arr[] = new int[5];
				arr[5] = 4 ; 
			} 
			catch (Exception e) 
			{
				System.out.println(e);
			}
			System.out.println("Inside First Try Block");
		} 
		catch (Exception e) 
		{
			System.out.println("Exception Gota");
		}

	}

}
