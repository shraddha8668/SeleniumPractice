package PageEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilty.ElementMethods;
import utilty.Locators;


public class LoginPage extends Locators {
	
private WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
//	@FindBy(name = "UserName")
//	WebElement txtUserName ;
//	
//	@FindBy(name = "Password")
//	WebElement txtPassword ;
//	
//	@FindBy(css  = ".btn")
//	WebElement btnSubmit ;
//	
	public HomePage performLogin(String un, String password) {
		ElementMethods.performEnterText(txtUserName, un);
		ElementMethods.performEnterText(txtPassword, password);
		btnSubmit.click();
		return new HomePage(driver);
	}

}
