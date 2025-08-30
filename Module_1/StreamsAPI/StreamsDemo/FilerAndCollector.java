package StreamsDemo;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FilerAndCollector 
{
	public static void main(String[] args) 
	{
		List<Integer> list = new ArrayList<Integer>();
		
		list.add(1);
		list.add(8);
		list.add(9);
		list.add(7);
		list.add(4);
		list.add(6);
		
		List<Integer> result = list.stream()
				.filter(x -> x%2 == 0)
				.collect(Collectors.toList());
		
		System.out.println("Orginal List -> "+list);
		System.out.println("Stream List -> "+result);
		
		
	}
}
