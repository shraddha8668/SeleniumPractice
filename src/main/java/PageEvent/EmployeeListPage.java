package PageEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import utilty.Locators;



public class EmployeeListPage extends Locators {
	

	private WebDriver driver ;
	
	public EmployeeListPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public CreateEmployeePage clickCreateNew() {
		lnkCreateNew.click();
		return new CreateEmployeePage(driver);
		
	}
	
	public HomePage clickLogOff() {
		lnkLogoff.click();
		return new HomePage(driver);
	}
}
