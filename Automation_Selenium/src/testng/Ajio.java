package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Ajio {
@Test(groups = "smoke")
public void launch() {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.ajio.com/?srsltid=AfmBOorNl3r9GwtWgg-VOinuR9AMnWOne8Volu9mnekjRA1GiHe2vug0");
	Reporter.log("Ajio is launched",true);
}
}
