package Day43;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HardvsSoftAssertions
{

	//@Test
	void HardAssertions()
	{
		System.out.println("this is testing");
		
		Assert.assertEquals(1,2);
		
		System.out.println("Print this for me");
		
		
	}
	
	@Test
	void SoftAssertions()
	{
		System.out.println("this is testing");
		
		SoftAssert sa = new SoftAssert();
		
		sa.assertEquals(1,2);
		
		System.out.println("Print this for me");
		sa.assertAll();   //mandatory 
		
	}
	
	
	
	
	
	
}
