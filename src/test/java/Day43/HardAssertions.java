package Day43;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertions 
{

	@Test
	void abc()
	{
		//Assert.assertEquals(1, 1); //passed
		//Assert.assertNotEquals(1, 2); //passed
		//Assert.assertTrue(false); //failed
		//Assert.assertTrue(true); //passed
		//Assert.assertFalse(true); //failed
		Assert.assertFalse(false); //passed
		
	}
	
	
	
	
	
	
}
