package Reducers;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class AggeratedFunction {

	public static void main(String[] args) {
		
		List<Integer> list = new ArrayList<>();
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		list.add(5);
		list.add(22);
		
		long total = list.stream().filter(x->x%2==0).count();
		
		long max = list.stream().max((x,y)->x>y?1:-1).get();
		
		long min = list.stream().min((x,y)->x>y?1:-1).get();
		
		System.out.println(total);
		System.out.println(max);
		System.out.println(min);
		
		System.out.println("Interation -> ");
		Stream.iterate(0,n->n+2).limit(10).forEach(x->System.out.print(x+" "));
	}

}
