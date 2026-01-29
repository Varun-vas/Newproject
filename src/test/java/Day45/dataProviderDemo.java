package Day45;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataProviderDemo 
{

	WebDriver driver;
	
	@BeforeClass
	void setup()
	{
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test(dataProvider="dp")
	void login(String email, String pwd) throws InterruptedException
	{
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")).sendKeys(email);
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")).sendKeys(pwd);
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button")).click();
		Thread.sleep(2000);
		boolean status=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[1]/span/h6")).isDisplayed();
		if(status=true)
		{
			Assert.assertTrue(true);
		}
			
			else
			{	
				Assert.fail();	
				
		}
	}
	
	@AfterClass
	void teardown()
	{
		
		driver.close();
	}
	
	
	
	@DataProvider(name="dp", indices = {0,6,1})
	Object[][] logindata()
	{
		Object data[][] = {
				            {"abc@gmail.com","test@123"},
				            {"xyz@gmail.com","testing@123"},
				            {"klp@gmail.com","tester@123"},
				            {"aws@gmail.com","tested@123"},
				            {"qwe@gmail.com","tests@123"},
				            {"omg@gmail.com","test@123"},
				            {"Admin","admin123"}
				
		                  };
		return data;
		
		
		
	}
	
	
	
	
	
}
