package testng;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;



@Listeners(ListernersImplementation.class)
public class ListernersTestScript extends ListenersBaseClass{

	@Test
	public void login() {
		driver.findElement(By.partialLinkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("virat18rcb@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("virat@rcb");
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		Assert.assertEquals(driver.getTitle(),"Demo Web Shop","HomePage Is Not Displayed");
		Reporter.log("Homepage is displayed",true);
	}
}
