package pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnStaleElementReferenceException {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://demowebshop.tricentis.com/");
	
	
//	WebElement searchtf = driver.findElement(By.id("small-searchterms"));
//	searchtf.sendKeys("mobiles",Keys.ENTER);
//	searchtf.sendKeys("shoes");
	
	//how to avoid the exception
	
	WelcomePage wp=new WelcomePage(driver);
	wp.getSearch().sendKeys("mobiles",Keys.ENTER);
	wp.getSearch().sendKeys("shoes");
}
}
