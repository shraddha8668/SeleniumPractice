package PageEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;


import utilty.ElementMethods;
import utilty.Locators;

public class CreateEmployeePage extends Locators{
private WebDriver driver;
	
	public CreateEmployeePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public EmployeeListPage createNew(String name, String durationworked,  String salary,String email, String visibleText) {
		ElementMethods.performEnterText(txtName, name);
		ElementMethods.performEnterText(txtDuration, durationworked);
		ElementMethods.performEnterText(txtSalary, salary);
		ElementMethods.performEnterText(txtEmail, email);
		ElementMethods.dropDownSelect(txtGrade, visibleText);
		
		btnCreate.click();
		return new EmployeeListPage(driver);
		
		
	}
	
}
