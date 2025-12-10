package assignment;

import java.time.LocalDateTime;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cricbuzz {
public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	String date = LocalDateTime.now().toString().replace(":","-");
	
	driver.get("https://www.cricbuzz.com/");
	WebElement ele = driver.findElement(By.xpath("//button[text()='More Videos']"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].scrollIntoView(false)",ele);
	Thread.sleep(2000);
	js.executeScript("arguments[0].click()",ele);
	Thread.sleep(2000);
	List<WebElement> img = driver.findElements(By.tagName("img"));
	System.out.println(img.size());
	Thread.sleep(2000);
	
	js.executeScript("scrollTo(0,document.body.scrollHeight)");
	Thread.sleep(2000);
	
    
	
	
}
}
