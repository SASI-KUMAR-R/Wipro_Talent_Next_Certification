package StreamsDemo;

import java.util.ArrayList;
import java.util.List;

public class FilterAndForEach {

	public static void main(String[] args) 
	{
		List<Integer> list = new ArrayList<>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);
		
		list.stream().filter(x -> x%2==1).forEach(x->System.out.println(x+" "));

	}

}
