package Day44;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethods
{

	@Test(priority=1)
	void openapp()
	{
		Assert.assertTrue(true);
	}
	
	@Test(priority=2, dependsOnMethods= {"openapp"})
	void login()
	{
		Assert.assertTrue(false);
	}
	
	@Test(priority=3, dependsOnMethods= {"login","openapp"})
	void advsearch()
	{
		Assert.assertTrue(true);
	}
	
	@Test(priority=4, dependsOnMethods= {"openapp"})
	void logout()
	{
		Assert.assertTrue(true);
	}
	
	
	
	
	
	
}
