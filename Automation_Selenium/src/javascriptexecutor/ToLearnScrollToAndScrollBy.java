package javascriptexecutor;

import java.time.LocalDateTime;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnScrollToAndScrollBy {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	String Timestamp = LocalDateTime.now().toString().replace(":", "-");
	
	driver.get("https://www.cricbuzz.com/");
	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("window.scrollTo(0,1000)");
	js.executeScript("window.scrollBy(0,800)");
	js.executeScript("window.scrollTo(0,5000)");
	
}
}
