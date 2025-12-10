package testng;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestScriptForElectronics extends BaseClassOfDemoWebShop{

	@Test(groups = "System Testing")
	public void clickonElectronics() {
		driver.findElement(By.partialLinkText("ELECTRONICS")).click();
		if(driver.getTitle().equals("Demo Web Shop. Electronics"))
			Reporter.log("Electronicspage is displayed",true);
		else
			Reporter.log("Electronicspage is not displayed",true);
	}
}
