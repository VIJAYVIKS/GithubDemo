package demo;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnSwitchToUsingBreak {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://shoppersstack.com/products_page/57");
		Thread.sleep(10000);
		driver.findElement(By.id("compare")).click();
		
		Set<String> allwindowsIds = driver.getWindowHandles();
		for(String ids:allwindowsIds)
		{
			driver.switchTo().window(ids);
			String url = driver.getCurrentUrl();
			if(url.equals("https://www.flipkart.com/")) {
				driver.manage().window().maximize();
				Thread.sleep(5000);
			break;
			}
			else if(url.equals("https://www.amazon.in/")) {
			}
		}
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.manage().window().minimize();
		Thread.sleep(2000);
		driver.manage().window().fullscreen();
		driver.quit();
	}
	

}
