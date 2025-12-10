package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnByAxis {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("file:///C:/Users/VIMAL%20JR/OneDrive/Documents/Movie%20Table.html");
	Thread.sleep(2000);
	
	String rating = driver.findElement(By.xpath("//td[text()='Kantara']/following-sibling::td[2]")).getText();
	String collection = driver.findElement(By.xpath("//td[text()='KGF']/following-sibling::td[1]")).getText();
	String position = driver.findElement(By.xpath("//td[text()='Kantara']/preceding-sibling::td[1]")).getText();
	System.out.println(rating);
	System.out.println(collection);
	System.out.println(position);
}
}
