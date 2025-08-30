package PredicateDemo;

import java.util.Arrays;

public class PredicateExample {

	public static void main(String[] args) {
		
		String arr[] = {"Chennai","Delhi","Mumbai","China"};
		BiggerThan5 b = new BiggerThan5() ;
		Arrays.stream(arr).filter(b).forEach(System.out::println);

	}

}
