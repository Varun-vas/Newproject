package Day44;

import org.testng.annotations.Test;

public class SignUpTest 
{

	@Test(priority=1, groups= {"regression"})
	void signupbyemail()
	{
		System.out.println("This is sign up by email");
	}
	
	
	@Test(priority=2, groups= {"regression"})
	void signupbygoogle()
	{
		System.out.println("This is sign up by google");
	}
	
	
	@Test(priority=3, groups= {"regression"})
	void signupbymicrosoft()
	{
		System.out.println("This is sign up by microsoft");
	}
	
	
	
	
	
	
}
