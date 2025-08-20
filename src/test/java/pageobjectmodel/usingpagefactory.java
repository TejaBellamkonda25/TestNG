package pageobjectmodel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class usingpagefactory {
	
	WebDriver driver;
	//Constructor
	usingpagefactory(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
  //locators
	     @FindBy(xpath="//input[@placeholder='Username']")
	     WebElement username;
           @FindBy(xpath="//input[@placeholder='Password']")
           WebElement password;
	       @FindBy(xpath="//button[normalize-space()='Login']")
	       WebElement login;
	       
	       
	 public void setusername(String user) {
		 username.sendKeys(user);
	 }
	 public void setpassword(String pwd)
	 {
		 password.sendKeys(pwd);
	 }
      public void clicklogin() {
    	  login.click();
      }
      
      
      
}

