package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnXpathByDependentandIndependent2 {
public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://www.flipkart.com/search?q=blanket&otracker=search&otracker1=search&marketplace=FLIPKART&as-show=on&as=off");
    Thread.sleep(2000);
    
    String price = driver.findElement(By.xpath("(//a[text()='AYKA Geometric Double, King AC Blanket for  Heavy Winte...'])[1]/..//span[text()='45% off']")).getText();
    System.out.println(price);
}
}
