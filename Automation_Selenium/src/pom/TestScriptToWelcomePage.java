package pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestScriptToWelcomePage {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("https://demowebshop.tricentis.com/");
	
	WelcomePage wp=new WelcomePage(driver);
	wp.getRegisterlink().click();
	RegisterPage rp=new RegisterPage(driver);
	rp.getFirstname().sendKeys("Vijay");
	rp.getLastname().sendKeys("c");
	rp.getEmail().sendKeys("vj@gdfu");
	rp.getPassword().sendKeys("12556");
	rp.getConfirmpassword().sendKeys("265964");
	rp.getRegbtn().click();
}
}
