package assignment;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipKartDependentandIndependent {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://www.flipkart.com/");
	String current = driver.getCurrentUrl();
	Thread.sleep(2000);
	
	if(current.equals("https://www.flipkart.com/"))
	{
		System.out.println("FlipKart Web Page is Displayed");
	}
	
	driver.findElement(By.xpath("//input[contains(@placeholder,'Search for Products, Brands and More')]")).sendKeys("mobile MOTOROLA Edge 60 Pro (Pantone Shadow, 256 GB)  (8 GB RAM)");
	Thread.sleep(2000);

	driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
	
	driver.findElement(By.xpath("//div[contains(text(),'MOTOROLA Edge 60 Pro (Pantone Shadow, 256 GB)')]/../../..//div[contains(text(),'Bank Offer')]")).click();
	
	Set<String>allwindowids = driver.getWindowHandles();
	for(String id:allwindowids) {
		{
			driver.switchTo().window(id);
			String url = driver.getCurrentUrl();
			if(url.equals("https://www.flipkart.com/motorola-edge-60-pro-pantone-shadow-256-gb/p/itm3823c3f8f3cc9?pid=MOBH9C9JEHCZYHF2&lid=LSTMOBH9C9JEHCZYHF2YESB5E&marketplace=FLIPKART&q=mobile+MOTOROLA+Edge+60+Pro+%28Pantone+Shadow%2C+256+GB%29++%288+GB+RAM%29&store=tyy%2F4io&srno=s_1_1&otracker=search&otracker1=search&fm=organic&iid=1209dbab-7df2-40d0-bd53-b33c763f16ef.MOBH9C9JEHCZYHF2.SEARCH&ppt=hp&ppn=hp&ssid=4mqdqdfusw0000001763438599533&qH=17c6667d504100e7"))
	        Thread.sleep(2000);
		}
	driver.findElement(By.xpath("//span[contains(text(),'MOTOROLA Edge 60 Pro (Pantone Shadow, 256 GB)')]")).click();
	Thread.sleep(2000);
}
}
}
