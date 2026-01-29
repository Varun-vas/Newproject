package Day43;

import org.testng.annotations.*;

public class AllAnatations 
{

	@BeforeSuite
	void aws()
	{
		System.out.println("this is before suite");
	}
	
	@AfterSuite
	void we()
	{
		System.out.println("this is after suite");
	}
	
	@BeforeMethod
	void mno()
	{
		System.out.println("this is before method");
	}
	
	@AfterMethod
	void rt()
	{
		System.out.println("this is after method");
	}
	
	@BeforeClass
	void klp()
	{
		System.out.println("this is before class");
	}
	
	@AfterClass
	void yu()
	{
		System.out.println("this is after class");
	}
	
	@BeforeTest
	void jkl()
	{
		System.out.println("this is before test");
	}
	
	@AfterTest
	void bh()
	{
		System.out.println("this is after test");
	}
	
	@Test
	void lop()
	{
		System.out.println("This is test 1");
	}
	
	@Test
	void hp()
	{
		System.out.println("This is test2");
	}
	
	
	
	
	
	
	
	
}
