package testng;

import java.io.File;
import java.io.IOException;


import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListernersImplementation extends ListenersBaseClass implements ITestListener
{
   @Override
   public void onTestSuccess(ITestResult result) {
	   Reporter.log("Test Script is pass",true);
   }
   
   @Override
   public void onTestFailure(ITestResult result) {
	   Reporter.log("Test Script is failure",true);
	   TakesScreenshot ts=(TakesScreenshot) driver;
	   File temp=ts.getScreenshotAs(OutputType.FILE);
	   File dest=new File("./screenshots/Listerners.png");
	   try {
		FileHandler.copy(temp, dest);
	} catch (IOException e) {
		e.printStackTrace();
	}
   }
   
   @Override
   public void onTestSkipped(ITestResult result)
   {
	   Reporter.log("Test script is skipped",true);
   }
}
