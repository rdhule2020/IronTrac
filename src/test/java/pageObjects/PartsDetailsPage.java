package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class PartsDetailsPage extends BasePage{

	public PartsDetailsPage(WebDriver driver) {
		super(driver);
	}

	
	@FindBy(xpath="//div[@class='customer-text line-height-32 mb-0 text-wrap k-tooltip-target']")WebElement partsDetailsTitle;
	
	public boolean get_PartsDetailsTitle() {
	    try {
	        wait.until(ExpectedConditions.visibilityOf(partsDetailsTitle));
	        return partsDetailsTitle.isDisplayed();
	    } catch (Exception e) {
	        return false;   // message not found
	    }
	}
}
