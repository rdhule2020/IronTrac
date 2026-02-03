package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FacilitiesListingPage extends BasePage{
	
	public  FacilitiesListingPage(WebDriver driver)
	{
		super(driver);
	}
	
	//Add Facilities Page
	private By btn_AddFacilities = By.xpath("//span[text()='Add Facilities']");
	private By txt_Name = By.xpath("//input[@placeholder='Enter Name']");
	private By btn_Cancel = By.xpath("//button[text()=' Cancel ']");
	private By btn_Submit = By.xpath("//button[text()=' Submit ']");
	@FindBy(xpath="//div[text()=' Name is required ']")WebElement ValidateError;
	@FindBy(xpath="//div[text()=' Facility added successfully ']")WebElement ToastMessage;
	
	public void click_AddFacilities()
	{
		click(btn_AddFacilities);
	}
	
	public void set_Name(String value)
	{
		sendKeys(txt_Name, value);
	}
	
	public void click_Cancel()
	{
		click(btn_Cancel);
	}
	
	public void click_Submit()
	{
		click(btn_Submit);
	}
	
	public String get_ErrorMessage()
	{
		try {
		return ValidateError.getText();
		}catch(Exception e)
		{
			return e.getMessage();
		}
	}
	
	public String get_ToastMessage()
	{
		try {
		return ToastMessage.getText();
		}catch(Exception e)
		{
			return e.getMessage();
		}
	}
	

}
