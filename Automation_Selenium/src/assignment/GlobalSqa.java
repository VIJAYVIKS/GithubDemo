package assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class GlobalSqa {
public static void main(String[] args) throws IOException {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	String timestamp = LocalDateTime.now().toString().replace(":", "-");
	
	driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
	WebElement iframe = driver.findElement(By.xpath("(//iframe[@class='demo-frame'])[1]"));
    driver.switchTo().frame(iframe);
    
    WebElement img = driver.findElement(By.xpath("//h5[text()='High Tatras']"));
    WebElement trash = driver.findElement(By.xpath("//h4[text()=' Trash']"));
    WebElement img1 = driver.findElement(By.xpath("//h5[text()='High Tatras 2']"));
    
    Actions act=new Actions(driver);
    act.dragAndDrop(img, trash).perform();
    act.dragAndDrop(img1, trash).perform();
    driver.switchTo().parentFrame();
    
    driver.findElement(By.xpath("//a[text()='CheatSheets']")).click();
    driver.findElement(By.xpath("//a[text()='SQL Cheat Sheet']")).click();
    
    Set<String> allwin = driver.getWindowHandles();
    for(String id:allwin)
    {
    	driver.switchTo().window(id);
    	String url = driver.getCurrentUrl();
    	if(url.equals("https://www.globalsqa.com/sql-cheat-sheet/"))
    	break;
    }
    
    WebElement sqlimage = driver.findElement(By.xpath("(//img[@decoding='async'])[7]"));
    act.scrollToElement(sqlimage).perform();
    TakesScreenshot ts=(TakesScreenshot)driver;
    File temp=ts.getScreenshotAs(OutputType.FILE);
    File dest=new File("./screenshots/"+timestamp+".png");
    FileHandler.copy(temp,dest);
    
}
}
