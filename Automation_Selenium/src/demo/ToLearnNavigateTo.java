package demo;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnNavigateTo {
public static void main(String[] args) throws MalformedURLException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	//driver.navigate().to("https://www.instagram.com/");
	driver.navigate().to(new URL("https://www.instagram.com/"));
	driver.quit();
}
}
