package Day44;

import org.testng.annotations.Test;

public class LoginTest 
{

	@Test(priority=1, groups= {"sanity"})
	void loginbyemail()
	{
		System.out.println("This is login by email");
	}
	
	@Test(priority=2, groups= {"sanity"})
	void loginbygoogle()
	{
		System.out.println("This is login by google");
	}
	
	@Test(priority=3, groups= {"sanity"})
	void loginbymicrosoft()
	{
		System.out.println("This is login by microsoft");
	}
	
	
	
}
