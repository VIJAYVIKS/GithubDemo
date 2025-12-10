package testng;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class TestScriptForComputers extends BaseClassOfDemoWebShop{
	
	@Test(groups = "Integration Testing")
	public void clickonComputers() {
		driver.findElement(By.partialLinkText("COMPUTERS")).click();
		if(driver.getTitle().equals("Demo Web Shop. Computers"))
			Reporter.log("Computerpage is displayed",true);
		else
			Reporter.log("Computerpage is not displayed",true);
	}

}
