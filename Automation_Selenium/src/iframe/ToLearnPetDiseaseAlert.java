package iframe;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToLearnPetDiseaseAlert {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://petdiseasealerts.org/");
	driver.findElement(By.linkText("Forecast Maps")).click();
    driver.findElement(By.xpath("(//a[text()='Go to map'])[1]")).click();
    driver.switchTo().frame(0);
    driver.findElement(By.name("Montana")).click();
}
}
