package interviewquestions;

import java.time.LocalDateTime;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnScrollTillBottom {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	String date = LocalDateTime.now().toString().replace(":","-");
	
	driver.get("https://www.cricbuzz.com/");
	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("scrollTo(0,document.body.scrollHeight)");
	Thread.sleep(2000);
	js.executeScript("scrollTo(0,-document.body.scrollHeight)");
}
}
