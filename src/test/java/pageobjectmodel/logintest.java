package pageobjectmodel;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class logintest {
	
	WebDriver driver;
	@BeforeClass
	void setup() {
		
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
     	driver.manage().window().maximize();
                                                                                                                                                                                     
	 }
	@Test
	void login() {
		
	loginpage  lp= new loginpage(driver);
	lp.setusername("Admin");
    lp.setpassword("admin123");
    lp.clicklogin();
    
    Assert.assertEquals(driver.getTitle(), "OrangeHRM");
    
}
	
	void teardown() {
		driver.close();
	}
	
	

}
