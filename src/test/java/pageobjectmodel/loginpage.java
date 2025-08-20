package pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginpage {
	//Constructor
	WebDriver driver;
	
	loginpage(	WebDriver driver)
	{
		this.driver = driver;
	}
	
	//locators

   By username_loc = By.xpath("//input[@placeholder='Username']");
   By password = By.xpath("//input[@placeholder='Password']");
   By login_button = By.xpath("//button[normalize-space()='Login']");
   
   
   // actions
   
   public void setusername(String username) {
	   driver.findElement(username_loc).sendKeys(username);
   }
   public void setpassword(String pwd) {
	   driver.findElement(password).sendKeys(pwd);
   }
   public void clicklogin() {
	   driver.findElement(login_button).click();
   }
	

}
