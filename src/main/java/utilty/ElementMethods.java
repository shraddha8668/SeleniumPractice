package utilty;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementMethods {
	public static void performEnterText(WebElement locator, String val){
		
		locator.clear();
		locator.sendKeys(val);
		
	}
	public static void sendDropDown(WebElement locator, String val) {
//		locator.click();
		locator.clear();
		locator.sendKeys(val);
		locator.sendKeys(Keys.ENTER);
	}
	public static void dropDownSelect(WebElement locator, String val) {
		Select select = new Select(locator);
		select.selectByVisibleText(val);
		
	}
	
	public static void clickOn(WebDriver driver,WebElement Locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(Locator));
		Locator.click();
		
	}

}
