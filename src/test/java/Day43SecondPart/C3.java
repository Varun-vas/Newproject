package Day43SecondPart;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class C3 
{

	@Test
	void edf()
	{
		System.out.println("This is edf");
	}
	
	@BeforeSuite
	void gh()
	{
		System.out.println("this is before suite");
	}
	
	@AfterSuite
	void ty()
	{
		System.out.println("This is after suite");
	}
	
	
	
	
	
	
	
	
}
