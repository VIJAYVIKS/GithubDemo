package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Flipkart {
		@Test(groups = "functionality")
		public void launch() {
			WebDriver driver=new ChromeDriver();
			driver.get("https://www.flipkart.com/");
			Reporter.log("Flipkart is launched",true);
		}
}
