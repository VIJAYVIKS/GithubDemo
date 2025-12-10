package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingDataFromPropertyFile {
public static void main(String[] args) throws IOException {
	
	//create object of fileinputStream to store location
	FileInputStream fs=new FileInputStream("./testdata/commondata.properties");
	
	//create file specific object
	Properties pro=new Properties();
	
	//Loading location into file type
	pro.load(fs);
	
	//calling read methods
	String url = pro.getProperty("url");
	System.out.println(url);
	String email = pro.getProperty("email");
	System.out.println(email);
	String pass = pro.getProperty("password");
	System.out.println(pass);
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get(url);
	driver.findElement(By.linkText("Log in")).click();
	driver.findElement(By.id("Email")).sendKeys(email);
	driver.findElement(By.id("Password")).sendKeys(pass);
	driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
}
}
