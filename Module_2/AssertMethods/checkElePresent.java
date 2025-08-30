
public class checkElePresent {
	
	public boolean checkele(int[] arr,int x) {
		
		for(int i : arr)
		{
			if( i == x)
			{
				return true ;
			}
		}
		
		return false ;
		
	}
}
