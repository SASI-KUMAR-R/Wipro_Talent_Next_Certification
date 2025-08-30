package PredicateDemo;

import java.util.function.Predicate;

public class BiggerThan5 implements Predicate<String>{
	
	@Override
	public boolean test(String t) {
		return t.length() > 5 ; 
	}

}
