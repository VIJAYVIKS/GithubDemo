package select;

import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLearnSingleSelect {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	String timestamp = LocalDateTime.now().toString().replace(":", "-");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("file:///C:/Users/VIMAL%20JR/OneDrive/Documents/Singleselect.html");
	WebElement mon = driver.findElement(By.id("month"));
	Select sel=new Select(mon);
	sel.selectByIndex(5);
	sel.selectByValue("10");
	sel.selectByVisibleText("Apr");
	
    WebElement year = driver.findElement(By.id("year"));
    Select sel1=new Select(year);
    sel1.selectByIndex(2);
    sel1.selectByValue("8");
    sel1.selectByVisibleText("2019");
	
	
}
}
