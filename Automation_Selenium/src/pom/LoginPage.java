package pom;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//Declaration
	
	@FindBy(id="Email")
	private WebElement emailtf;
	@FindBy(id="Password")
	private WebElement passwordtf;
	@FindBy(xpath ="//input[@type='submit'])[1])")
	private WebElement loginbtn;
	
	//Initialization
	
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	//call getter

	public WebElement getEmailtf() {
		return emailtf;
	}

	public WebElement getPasswordtf() {
		return passwordtf;
	}

	public WebElement getLoginbtn() {
		return loginbtn;
	}
}

