package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {

	@FindBy(xpath = "//a[text()='Register']")
	private WebElement registerlink;
	@FindBy(xpath = "//a[text()='Log in']")
	private WebElement login;
	@FindBy(id ="small-searchterms")
	private WebElement search;
	
	public WelcomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getRegisterlink() {
		return registerlink;
	}

	public WebElement getLogin() {
		return login;
	}

	public WebElement getSearch() {
		return search;
	}
	
	
	
	
}
