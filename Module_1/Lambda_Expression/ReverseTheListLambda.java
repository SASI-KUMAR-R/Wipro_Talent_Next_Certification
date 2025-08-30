import java.util.ArrayList;

public class ReverseTheListLambda {

	public static void main(String[] args) 
	{
		ArrayList<String> al = new ArrayList<>();
        al.add("apple");
        al.add("banana");
        al.add("cherry");
        al.add("date");
        al.add("elderberry");
        al.add("fig");
        al.add("grape");
        al.add("honeydew");
        al.add("kiwi");
        al.add("lemon");
       
        
        al.sort((x,y) -> y.compareTo(x));
        
        al.forEach(System.out::println);

	}

}
