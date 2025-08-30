import java.util.ArrayList;

public class ArrayListLambda {

	public static void main(String[] args) 
	{
		ArrayList<Integer> list = new ArrayList<>() ;
		
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		
//		list.forEach(i -> System.out.println(i)); 
		
		list.forEach(i -> {
			if(i%2 == 0)
			{
				System.out.println(i);
			}
		});

	}

}
