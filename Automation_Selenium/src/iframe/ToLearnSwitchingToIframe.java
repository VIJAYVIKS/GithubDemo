package iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnSwitchingToIframe {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://www.rediff.com/");
	//driver.switchTo().frame(0);
	//driver.switchTo().frame("moneyiframe");
	WebElement frame = driver.findElement(By.xpath("//iframe[@name='moneyiframe']"));
	driver.switchTo().frame(frame);
	driver.findElement(By.xpath("//span[text()='NSE']")).click();
	
	//switch back to main frame
	
	driver.switchTo().defaultContent();
	driver.findElement(By.linkText("Sign in")).click();
	//driver.switchTo().parentFrame();
}
}
