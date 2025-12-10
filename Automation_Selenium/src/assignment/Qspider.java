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
import org.openqa.selenium.support.ui.Select;


public class Qspider {
public static void main(String[] args) throws IOException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	String Timestamp = LocalDateTime.now().toString().replace(":", "-");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://demoapps.qspiders.com/");
	driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
	driver.findElement(By.xpath("//section[text()='Dropdown']")).click();
	driver.findElement(By.xpath("//input[@placeholder='enter your number']")).sendKeys("1234567890");
    driver.findElement(By.xpath("//input[@id='male']")).click();
    WebElement country = driver.findElement(By.id("select3"));
    Select count=new Select(country);
    count.selectByVisibleText("India");
    WebElement state = driver.findElement(By.id("select5"));
    Select stat=new Select(state);
    stat.selectByVisibleText("Karnataka"); 
    /*WebElement city = driver.findElement(By.xpath("//option[text()='Select City']"));
    Select cty=new Select(city);
    cty.selectByVisibleText("Mandya"); */
    driver.findElement(By.xpath("//a[text()='Multi Select']")).click();
    driver.findElement(By.xpath("//option[text()='Mens Casual Premium ...']")).click();
    driver.findElement(By.xpath("//button[text()='Add']")).click();
    TakesScreenshot ts=(TakesScreenshot)driver;
	File temp = ts.getScreenshotAs(OutputType.FILE);
	File dest=new File("./screenshots/"+Timestamp+".png");
	FileHandler.copy(temp, dest);
    driver.findElement(By.xpath("//a[text()='Search With Select']")).click();
    driver.findElement(By.id("selectPhone")).sendKeys("1234569870");
    driver.findElement(By.xpath("(//input[@type='text'])[3]/../../..//div[@aria-hidden='true']")).click();
    driver.findElement(By.xpath("//div[text()='male']")).click(); 
    
    
}
}
