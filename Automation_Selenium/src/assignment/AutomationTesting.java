package assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class AutomationTesting {
public static void main(String[] args) throws IOException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	String timestamp = LocalDateTime.now().toString().replace(":","-");
	
	
	driver.get("https://demo.automationtesting.in/Frames.html");
	
	driver.findElement(By.xpath("//a[text()='Iframe with in an Iframe']")).click();
	WebElement outer = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
	driver.switchTo().frame(outer);

	
	WebElement inner = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
	driver.switchTo().frame(inner);
	
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Selenium");
	driver.switchTo().defaultContent();
	
	TakesScreenshot ts= (TakesScreenshot)driver;
	File temp = ts.getScreenshotAs(OutputType.FILE);
	File dest = new File("./screenshots"+timestamp+".png");
	FileHandler.copy(temp,dest);
	
	driver.findElement(By.xpath("//a[text()='Single Iframe '] ")).click();
	
	WebElement single = driver.findElement(By.xpath("//iframe[@name='SingleFrame']"));
	driver.switchTo().frame(single);
	
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Automation");
	TakesScreenshot ts1= (TakesScreenshot)driver;
	File temp1 = ts1.getScreenshotAs(OutputType.FILE);
	File dest1 = new File("./screenshots"+timestamp+".png");
	FileHandler.copy(temp1,dest1);
}
}
