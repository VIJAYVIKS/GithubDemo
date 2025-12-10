package testng;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestSciptForBooks extends BaseClassOfDemoWebShop{

	@Test(groups = "System Testing")
	public void clickonBooks() {
		driver.findElement(By.partialLinkText("BOOKS")).click();
		if(driver.getTitle().equals("Demo Web Shop. Books"))
			Reporter.log("Bookpage is displayed",true);
		else
			Reporter.log("bookpage is not displayed",true);
	}
}
