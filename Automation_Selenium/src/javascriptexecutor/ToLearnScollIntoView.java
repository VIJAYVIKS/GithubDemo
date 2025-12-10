package javascriptexecutor;

import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnScollIntoView {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	String date = LocalDateTime.now().toString().replace(":","-");
	
	driver.get("https://www.cricbuzz.com/");
	WebElement ele = driver.findElement(By.xpath("//button[text()='More Photos']"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView(true)",ele);
	ele.click();
	
}
}
