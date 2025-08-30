
public class ifaceDemo {

	public static void main(String[] args) 
	{
		iface i = (x,y) -> (x+y) ;
		
		int ans = i.add(10,20) ;
		System.out.println(ans);
		
		

	}

}
