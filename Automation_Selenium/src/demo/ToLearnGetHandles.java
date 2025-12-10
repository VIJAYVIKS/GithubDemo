package demo;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnGetHandles {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://shoppersstack.com/products_page/51");
	Thread.sleep(1000);
	driver.findElement(By.id("compare")).click();
	
	Set<String>allwindowids = driver.getWindowHandles();
	//System.out.println(allwindowids);
	
	for(String id:allwindowids) {
		System.out.println(id);
	}
}
}
