package Day42;

import org.testng.annotations.Test;

public class FirstTestCase 
{
    @Test(priority=1)
	void openapp()
	{
	    System.out.println("open app");  
	}
	
    @Test(priority=2)
	void login()
	{
		System.out.println("login");
	}
	
    @Test(priority=3)
	void logout()
	{
		System.out.println("logout");
	}
	
	
	
	
	
}
