package PageEvent;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilty.Locators;

public class HomePage extends Locators {
	
	private WebDriver driver;
	private WebDriverWait wait;
	
	public HomePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
//	@FindBy(linkText = "Login")
//	WebElement lnkLogin ;
//	
//	@FindBy(linkText = "Employee List")
//	WebElement lnkEmployeeList ;
	
	public LoginPage clickLogin() {
		lnkLogin.click();;
		return new LoginPage(driver);
	}
	
	public EmployeeListPage clickEmployeeList() {
		lnkEmployeeList.click();
		return new EmployeeListPage(driver);
	}

}
