package GuessTheOuput;

public class Tester {

	public static void main(String[] args) 
	{
		try {
			throw new MyException("Sending this is from main try block");
		}
		catch (Exception e) {
			System.out.println("Inside Catch");
			System.out.println(e);
		}

	}

}
