package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ToLearnAnnotationAttributes {

	@Test(priority = 1,invocationCount = 6,threadPoolSize = 2)
	public void login()
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
	}
	@Test
	public void register()
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
	}
}
