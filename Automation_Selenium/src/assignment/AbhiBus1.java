package assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbhiBus1 {
public static void main(String[] args) throws IOException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	String timestamp = LocalDateTime.now().toString().replace(":", "-");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://www.abhibus.com/?utm_source=google&utm_medium=cpc&utm_campaign=Abhibus_Brand&utm_term=abhibus&utm_content=Brand&gad_source=1&gad_campaignid=14578306550&gbraid=0AAAAABNk5Gtk1RSbDc-kL_1dh_m6duL-r&gclid=Cj0KCQiAoZDJBhC0ARIsAERP-F-8el8SKkyp51YoidpNknLwkGY-VEvbjKwjc4Tv1Y2zs8icz48_s4oaAotCEALw_wcB");
	WebElement view = driver.findElement(By.xpath("(//div[@class='row card-body  light  sm'])/.. //a[contains(@color,'primary')][1]"));
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].click()",view);
	String text = driver.findElement(By.xpath("((//h5[text()='LVP Travels'])[1]/../../../../..//div[@class=' col'])[6]")).getText();
	System.out.println(text);
	driver.findElement(By.xpath("//span[text()='Offers']")).click();
	js.executeScript("scrollTo(0,-document.body.scrollHeight)");
	driver.findElement(By.xpath("//img[@title='Get Upto Rs.300  Cashback Using POP']"));
	driver.findElement(By.xpath("(//span[contains(text(),'View Details')])[18]")).click();
	TakesScreenshot ts=(TakesScreenshot)driver;
	File temp = ts.getScreenshotAs(OutputType.FILE);
	File dest=new File("./screenshots/"+timestamp+".png");
	FileHandler.copy(temp, dest);
}
}
