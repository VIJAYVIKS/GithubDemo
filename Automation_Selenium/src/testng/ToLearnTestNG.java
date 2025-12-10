package testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class ToLearnTestNG {

	@Test
	public void demo() {
		Reporter.log("welcome to testng",true);
	}
	@Test(priority = -1,invocationCount = 3,threadPoolSize = 2)
	public void register() {
		Reporter.log("register testcase executed",true);
	}
	@Test(invocationCount = 4)
	public void login() {
		Reporter.log("login testcase executed",true);
	}
		
}
