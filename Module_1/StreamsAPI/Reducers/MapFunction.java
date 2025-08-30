package Reducers;

import java.util.ArrayList;
import java.util.List;

public class MapFunction {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<>();
		list.add("One") ;
		list.add("Three") ;
		list.add("Five") ;
		list.add("Seven") ;
		
		list.stream().map(String::toUpperCase).forEach(System.out::println);
	}

}
