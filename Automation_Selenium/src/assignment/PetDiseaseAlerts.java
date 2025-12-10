package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PetDiseaseAlerts {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://petdiseasealerts.org/");
	WebElement signup = driver.findElement(By.xpath("//a[text()=Sign Up']"));
	System.out.println(signup.isDisplayed());
	signup.click();
	Thread.sleep(5000);
	
	WebElement checkbox = driver.findElement(By.xpath("//input[@type='checkbox']"));
	checkbox.click();
	System.out.println(checkbox.isSelected());
	
	boolean enable = driver.findElement(By.xpath("//button[text()='Sign Up']")).isEnabled();
	System.out.println(enable);
}
}
