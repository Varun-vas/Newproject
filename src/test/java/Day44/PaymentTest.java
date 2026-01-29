package Day44;

import org.testng.annotations.Test;

public class PaymentTest 
{

	@Test(priority=1, groups= {"sanity","regression","functional"})
	void paymentinRs()
	{
		System.out.println("This is in Rupees");
	}
	
	

	@Test(priority=2, groups= {"sanity","regression","functional"})
	void paymentinSS()
	{
		System.out.println("This is in Dollar");
	}
	
	
	
	
	
	
	
}
