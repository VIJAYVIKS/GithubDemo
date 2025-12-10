package assignment;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment4 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://shoppersstack.com/products_page/27");
		Thread.sleep(20000);
		
		driver.findElement(By.id("compare")).click();
		Thread.sleep(5000);
		Set<String> allWindowIds = driver.getWindowHandles();
		for(String id : allWindowIds)
		{
			driver.switchTo().window(id);
			String url = driver.getCurrentUrl();
			
			
			if(url.equals("https://www.ebay.com/"))
			{		
				Point position = driver.manage().window().getPosition();
				System.out.println("X :" + position.getX());
				System.out.println("Y :" + position.getY());
			}
			
			else if(url.equals("https://www.amazon.in/"))
			{
				
				Dimension size = driver.manage().window().getSize();
				System.out.println("Height : " +size.height);
				System.out.println("Width : " +size.width);
			}
		}
		
		driver.quit();
		}
	}