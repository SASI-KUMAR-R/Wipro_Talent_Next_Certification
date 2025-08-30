import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertFalse;
import org.junit.jupiter.api.Test;

class sortedArrayAssertTest {

	@Test
	void test() {
		int arr[] = {3,2,1};
		int result[] = {1,2,3};
		sortedArrayAssert s = new sortedArrayAssert();
		int sortArr[] = s.sorted(arr);
		assertArrayEquals(result,sortArr);
	}
	
	@Test
	void test1()
	{
		int arr[] = {3,2,1}; 
		checkElePresent c = new checkElePresent() ;
		boolean result = c.checkele(arr,4) ;
		assertFalse(result);
	}

}
