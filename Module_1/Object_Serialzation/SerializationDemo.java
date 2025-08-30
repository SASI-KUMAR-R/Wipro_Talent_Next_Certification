import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SerializationDemo {

	public static void main(String[] args) {
		
		try {
			MyClass object1 = new MyClass("Hello",19,4d);
			System.out.println("Object-1 " + object1);
			FileOutputStream fos = new FileOutputStream("Serial") ;
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(object1);
			oos.flush();
			oos.close();
		} catch (Exception e) {
			System.out.println(e);
			System.exit(0);
		}

	}

}
