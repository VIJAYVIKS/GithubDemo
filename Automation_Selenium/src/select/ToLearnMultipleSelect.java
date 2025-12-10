package select;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToLearnMultipleSelect {
public static void main(String[] args) {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	
	driver.get("file:///C:/Users/VIMAL%20JR/OneDrive/Documents/multiselect.html");
	
	WebElement month=driver.findElement(By.id("month"));
	Select sel=new Select(month);
	sel.selectByIndex(0);
	sel.selectByValue("5");
	sel.selectByVisibleText("Apr");
	sel.selectByValue("7");
	sel.selectByVisibleText("Aug");
	
	sel.deselectByIndex(0);
	sel.deselectByValue("5");
	sel.deselectByVisibleText("Apr");
	
	//to print first selected option
	
    WebElement first = sel.getFirstSelectedOption();
    System.out.println(first.getText());
    
    //to print all selected options
    
    List<WebElement> allselected = sel.getAllSelectedOptions();
    for(WebElement ele:allselected)
    {
    	System.out.println(ele.getText());
    }
	
}
}
