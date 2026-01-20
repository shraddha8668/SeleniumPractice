package utilty;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Locators {
	

	//Home Page
	@FindBy(linkText = "Login")
	protected WebElement lnkLogin ;
	
	@FindBy(linkText = "Employee List")
	protected WebElement lnkEmployeeList ;
	
	//Login Page
	@FindBy(name = "UserName")
	protected WebElement txtUserName ;
	
	@FindBy(name = "Password")
	protected WebElement txtPassword ;
	
	@FindBy(css  = ".btn")
	protected WebElement btnSubmit ;
	
	@FindBy(linkText = "Create New")
	protected WebElement lnkCreateNew ;
	
	@FindBy(linkText = "Log off")
	protected WebElement lnkLogoff ;
	
	@FindBy(id = "Name")
	protected WebElement txtName ;
	
	@FindBy(id = "DurationWorked")
	protected WebElement txtDuration ;
	
	@FindBy(id = "Email")
	protected WebElement txtEmail ;
	
	@FindBy(id = "Salary")
	protected WebElement txtSalary ;
	
	@FindBy(id = "Grade")
	protected WebElement txtGrade ;
	
	@FindBy(css= ".btn")
	protected WebElement btnCreate ;
	


}
