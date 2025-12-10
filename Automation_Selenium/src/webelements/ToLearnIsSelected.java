package webelements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnIsSelected {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://demowebshop.tricentis.com/");
	boolean select = driver.findElement(By.xpath("//input[@type='radio']")).isSelected();
	System.out.println(select);
	
	driver.findElement(By.xpath("//input[@type='radio']")).click();
	boolean selected = driver.findElement(By.xpath("//input[@type='radio']")).isSelected();
	System.out.println(selected);
}
}
