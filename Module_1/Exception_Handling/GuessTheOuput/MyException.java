package GuessTheOuput;

@SuppressWarnings("serial")
public class MyException extends Exception 
{
	String str1 ;
	public MyException(String str2) {
		str1 = str2 ; 
	}
	
	@Override
	public String toString() {
		return "Exception " + str1 ; 
	}
}
