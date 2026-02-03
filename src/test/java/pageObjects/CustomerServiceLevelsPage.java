package pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CustomerServiceLevelsPage extends BasePage{

	public CustomerServiceLevelsPage(WebDriver driver) {
		super(driver);
		
	}

	
	@FindBy(xpath="//span[text()='New Service Level']")WebElement btn_NewServiceLevel;
	@FindBy(xpath = "//*[text()='Which Service Level would you like to add?']//following::*//span[@class='k-button-icon k-icon k-i-caret-alt-down']")
	WebElement drp_SelectService;
	@FindBy(xpath="//ul[@class='k-list-ul']//li")List<WebElement> list_ServiceLevels;
	@FindBy(xpath="//button[@class='btn cancel-button button-width']")WebElement cancel_serviceLevel;
	@FindBy(xpath = "//button[@class='btn btn-primary add-new-button loader-padding button-width button-height ng-star-inserted']")
	WebElement submit_ServiceLevel;
	
	//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
	public void click_NewServiceLevel()
	{
		wait.until(ExpectedConditions.visibilityOf(btn_NewServiceLevel)).click();
		//Click_ElementByJS(btn_NewServiceLevel);
	}
	
	public void Select_ServiceLevel()
	{
		// Click to open dropdown
		Click_Element(drp_SelectService);
		
		
		// Get all options
 		List<WebElement> options =wait.until(
 		    ExpectedConditions.visibilityOfAllElements(list_ServiceLevels));
		
		// Select required option
		for (WebElement option : list_ServiceLevels) {
		    if (option.getText().equalsIgnoreCase("Service Level 5")) {
		    	Click_Element(option);
		        break;
		    }
		}

	}
	
	
	public void click_cancel_serviceLevel()
	{
		Click_Element(cancel_serviceLevel);;
	}
	
	public void click_submit_ServiceLevel()
	{
		Click_Element(submit_ServiceLevel);
	}
}
