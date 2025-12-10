package webelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnIsEnabled {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://www.instagram.com/?flo=true");
	boolean enable = driver.findElement(By.xpath("//button[@type='submit']")).isEnabled();
	System.out.println(enable);
	
}
}
