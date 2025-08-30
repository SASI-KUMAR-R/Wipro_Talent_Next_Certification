
public class Demo_TryCatch {

	public static void main(String[] args) 
	{
//		int a,b ; 
//		try {
//			a = 0 ;
//			b = 22 ; 
//			System.out.println(22/0);
//		}
//		catch (ArithmeticException e) {
//			System.out.println("Division By Zero Not Possible");
//		}
		
		try 
		{
			int i = Integer.parseInt(args[0]) ;
			System.out.println(i); 
		}
		catch (RuntimeException e) {
			System.out.println(e);
		}
//		catch (NumberFormatException e) 
//		{
//			System.out.println(e);
//		}
	}

}
