package assignment;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class AbhiBus {
public static void main(String[] args) throws IOException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	String Timestamp = LocalDateTime.now().toString().replace(":", "-");
	
	driver.get("https://www.abhibus.com/?utm_source=google&utm_medium=cpc&utm_campaign=Abhibus_Brand&utm_term=abhibus&utm_content=Brand&gad_source=1&gad_campaignid=14578306550&gbraid=0AAAAABNk5Gs1KgfhQd7YZPs9pcyO7W-36&gclid=CjwKCAiAlfvIBhA6EiwAcErpySn1PFkMc_e5e33r74v_9JnjgLIgeX8n1Eansr6jCuCvW0v9SyMkSBoC8VMQAvD_BwE");
	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("window.scrollTo(0,1000)");
	
	TakesScreenshot ts=(TakesScreenshot)driver;
	File temp = ts.getScreenshotAs(OutputType.FILE);
	File dest=new File("./screenshots"+Timestamp+".png");
	FileHandler.copy(temp, dest);
	
}
}
