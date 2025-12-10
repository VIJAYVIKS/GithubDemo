package assignment;

import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Myntra {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	String timestamp = LocalDateTime.now().toString().replace(":", "-");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://www.myntra.com/?utm_source=dms_google&utm_medium=dms_searchbrand_cpc&utm_campaign=dms_google_searchbrand_cpc_Search_Brand_Myntra_Brand_India_BM_TROAS_SOK_New&gad_source=1&gad_campaignid=20443628324&gbraid=0AAAAADoxBh6ym1Ev9mDaHXZcBXLAQzvF-&gclid=Cj0KCQiAoZDJBhC0ARIsAERP-F_UV6UtQa0APdCd92LGZ31MJmd2TQWEOHrsBKS3b9nHL4NzI--NrbUaAt8cEALw_wcB");
	driver.findElement(By.xpath("//span[text()='Profile']")).click();
	driver.findElement(By.xpath("//a[@data-track='login']")).click();
	driver.findElement(By.xpath("//input[@type='tel']")).sendKeys("1234567890");
	driver.findElement(By.xpath("//input[@type='checkbox']")).click();
	driver.findElement(By.xpath("//div[@class='submitBottomOption']")).click();
	
	
}
}
