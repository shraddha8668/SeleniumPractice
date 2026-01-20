package testng;

import org.testng.annotations.Test;

import PageEvent.CreateEmployeePage;
import PageEvent.EmployeeListPage;
import PageEvent.HomePage;
import PageEvent.LoginPage;

public class CreateEmpTest extends BaseTest{
	
	 @Test
	    public void verifyCreateEmployee() {

	     
	        HomePage homePage = new HomePage(driver);
	        LoginPage loginPage = homePage.clickLogin();
	        homePage = loginPage.performLogin("admin", "password");

	       
	        EmployeeListPage empListPage = homePage.clickEmployeeList();
	        CreateEmployeePage createEmpPage = empListPage.clickCreateNew();

	        empListPage = createEmpPage.createNew("user123","12",  "260000","user@gmail.com","Senior");
	        homePage = empListPage.clickLogOff();
	    }

}
