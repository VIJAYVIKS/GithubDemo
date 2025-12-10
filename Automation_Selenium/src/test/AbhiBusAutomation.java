package test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import java.io.File;

public class AbhiBusAutomation {
    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 1. Open abhibus.com
        driver.get("https://www.abhibus.com");
        Thread.sleep(3000);

        Actions act = new Actions(driver);

        // ---------------------------------------------------------
        // 2. Scroll till “Bangalore - Hyderabad”
        // (Home page has route list under "Top Bus Routes")
        // ---------------------------------------------------------
        WebElement route = driver.findElement(By.xpath("//a[contains(text(),'Bangalore to Hyderabad')]"));
        act.scrollToElement(route).perform();
        Thread.sleep(2000);

        // 3. Click on "View Buses" without using click()
        WebElement viewBuses = driver.findElement(By.xpath("//a[contains(text(),'Bangalore to Hyderabad')]/following::a[contains(text(),'View Buses')][1]"));
        act.moveToElement(viewBuses).click().perform();
        Thread.sleep(3000);

        // 4. Print the availability of the 1st bus option
        WebElement firstBus = driver.findElement(By.xpath("(//div[contains(@class,'bus-item')])[1]//span[contains(@class,'seats')]"));
        System.out.println("Availability of First Bus: " + firstBus.getText());

        // ---------------------------------------------------------
        // 5. Scroll till “Bus Booking Offers”
        // ---------------------------------------------------------
        WebElement offersSection = driver.findElement(By.xpath("//h2[contains(text(),'Bus Booking Offers')]"));
        act.scrollToElement(offersSection).perform();
        Thread.sleep(2000);

        // 6. Click on Bus Booking Offers
        act.moveToElement(offersSection).click().perform();
        Thread.sleep(2000);

        // 7. Scroll till last offer
        WebElement lastOffer = driver.findElement(By.xpath("(//div[contains(@class,'offer-card')])[last()]"));
        act.scrollToElement(lastOffer).perform();
        Thread.sleep(2000);

        // 8. Click on "View Details"
        WebElement viewDetails = driver.findElement(By.xpath("(//button[contains(text(),'View Details')])[last()]"));
        viewDetails.click();
        Thread.sleep(2000);

        // 9. Take screenshot
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("AbhiBusScreenshot.png");
        org.openqa.selenium.io.FileHandler.copy(src, dest);

        System.out.println("Screenshot taken successfully!");

        driver.quit();
    }
}

