import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Throws_Demo 
{
	@SuppressWarnings("unused")
	void m1() throws IOException
	{
		@SuppressWarnings("resource")
		FileInputStream fileInputStream = new FileInputStream("sasi.txt") ;
	}
	
}

class sub extends Throws_Demo{
	@SuppressWarnings("unused")
	void m1() throws FileNotFoundException
	{
		@SuppressWarnings("resource")
		FileInputStream fileInputStream = new FileInputStream("sasi.txt") ;
	}
}
