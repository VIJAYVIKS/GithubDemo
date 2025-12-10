package test;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Test {
public static void main(String[] args) throws InterruptedException, IOException {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	String timestamp = LocalDateTime.now().toString().replace(":", "-");
	
	driver.get("https://demoapps.qspiders.com/");
	driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//section[text()='Web Table']")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//a[text()='Dynamic Web Table']")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//td[text()='%']"));
	
	File temp = driver.findElement(By.xpath("")).getScreenshotAs(OutputType.FILE);
	File dest=new File("./screenshots"+temp+".png");
	FileHandler.copy(temp, dest);
}
}
