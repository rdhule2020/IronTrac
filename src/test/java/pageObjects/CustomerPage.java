package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CustomerPage extends BasePage{
	
	public CustomerPage(WebDriver driver)
	{
		super(driver);
	}

	
	@FindBy(xpath="//span[text()='New Customer']")WebElement btn_NewCustomer;
	@FindBy(xpath="//input[@placeholder='Search Name']")WebElement txt_CustName;
	@FindBy(xpath="//input[@id='DisplayName']")WebElement txt_DisplayName;
	@FindBy(xpath="//input[@id='phoneNumber']")WebElement txt_PhoneNumber;
	@FindBy(xpath="//input[@id='website']")WebElement txt_Website;
	@FindBy(xpath="//input[@id='locationName']")WebElement txt_LocationName;
	@FindBy(xpath="//input[@id='address1']")WebElement txt_Address1;
	@FindBy(xpath="//input[@id='address2']")WebElement txt_Address2;
	@FindBy(xpath="//input[@id='zipCode']")WebElement txt_zipCode;
	@FindBy(xpath="//input[@id='city']")WebElement txt_city;
	@FindBy(xpath="//input[@id='stateCode']")WebElement txt_State;
	@FindBy(xpath="//button[text()=' Cancel ']")WebElement btn_cancel;
	@FindBy(xpath="//button[@type='submit']")WebElement btn_submit;
	
	
	
	public void click_NewCustomer()
	{
		wait.until(ExpectedConditions.elementToBeClickable(btn_NewCustomer)).click();
	}
	
	public void set_Name(String value)
	{
		wait.until(ExpectedConditions.elementToBeClickable(txt_CustName)).sendKeys(value);
	}
	
	public void set_DisplayName(String value)
	{
		wait.until(ExpectedConditions.elementToBeClickable(txt_DisplayName)).sendKeys(value);
	}
	
	public void set_LocationName(String value)
	{
		wait.until(ExpectedConditions.elementToBeClickable(txt_LocationName)).sendKeys(value);
	}
	
	public void click_Cancel()
	{
		wait.until(ExpectedConditions.visibilityOf(btn_cancel)).click();
	}
	public void click_Submit()
	{
		wait.until(ExpectedConditions.elementToBeClickable(btn_submit)).click();
	}
	
	
	
	// Success and error Message Verification
	@FindBy(xpath = "//div[@class='k-notification-content']")
	WebElement success_Message;
	@FindBy(xpath = "//div[@class='k-notification-content']")
	WebElement error_Messsage;
	
	@FindBy(xpath="//a[text()=' Customers ']")WebElement breadcrumb_Customer;
	
	public String get_successMessage() {
	    try {
	        wait.until(ExpectedConditions.visibilityOf(success_Message));
	        return success_Message.getText().trim();
	    } catch (Exception e) {
	        return null;   // message not found
	    }
	}


	public String get_ErrorMessage()
	{
		try {
			wait.until(ExpectedConditions.visibilityOf(error_Messsage));
			return error_Messsage.getText().trim();
		}catch(Exception e)
		{
			return null;
		}
	}
	
	public void click_breadcrumb_Customer()
	{
		wait.until(ExpectedConditions.elementToBeClickable(breadcrumb_Customer)).click();
		
	}
	
	
	// Customer listing page
	
	@FindBy(xpath="//span[@class='k-icon k-i-filter']//parent::a[@title='Name Filter Menu']")WebElement filter_Name;
	@FindBy(xpath="//input[@class='k-textbox k-input k-input-md k-rounded-md k-input-solid ng-untouched ng-pristine ng-valid']")WebElement text_filter;
	@FindBy(xpath="//div[@class=\"k-popup k-grid-filter-popup\"]//kendo-dropdownlist[@textfield='text']/following::*/input")WebElement filter_value;
	@FindBy(xpath="//button[@type='reset']")WebElement filter_btn_clear;
	@FindBy(xpath="//button[@type='submit']")WebElement filter_btn;
	
	@FindBy(xpath="//tbody//tr[1]//td[1]/a")WebElement required_customer;
	
	public void click_NameFilter()
	{
		wait.until(ExpectedConditions.visibilityOf(filter_Name)).click();
		//Click_ElementByJS(filter_Name);
		
	}
	public void set_text_filter(String value)
	{
		wait.until(ExpectedConditions.elementToBeClickable(text_filter)).sendKeys(value);
	}
	public void set_filterValue(String value)
	{
		wait.until(ExpectedConditions.elementToBeClickable(filter_value)).sendKeys(value);
	}
	
	public void Click_filter()
	{
		Click_Element(filter_btn);
		
	}
	public void clear_filter()
	{
		Click_Element(filter_btn_clear);

	}
	
	public void select_required_customer()
	{
		wait.until(ExpectedConditions.visibilityOf(required_customer));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", required_customer);
	//required_customer.click();
		
	}
}
