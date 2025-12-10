package assignment;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	public class RedBusDependentandIndependent {
		public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			driver.get("https://www.redbus.in/");
			
			String current = driver.getCurrentUrl();
			//To check weather webpage is displayed or not-displayed...
			if(current.equals("https://www.redbus.in/"))
			{
				System.out.println("Red Bus Web Page is Displayed");
			}
			
			//Click on Train'
			
			driver.findElement(By.xpath("//span[text()='Train tickets']")).click();
			Thread.sleep(3000);
			
			//Click on Live train status
			
			driver.findElement(By.xpath("//span[text()='Live train status']")).click();
			Thread.sleep(2000);
			
			//Click on Profile
			driver.findElement(By.xpath("//button[@class='nav-icon']")).click();
			Thread.sleep(2000);
			
			//Click on Signup/Signin
			
			driver.findElement(By.xpath("//button[contains(text(),'SignUp')]")).click();
			Thread.sleep(2000);
			
			//enter a number
			
			driver.findElement(By.xpath("//input[@placeholder='Enter your mobile number']")).sendKeys("9876543210");
		}
	}

