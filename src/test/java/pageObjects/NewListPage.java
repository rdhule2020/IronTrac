package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class NewListPage extends BasePage{

	public NewListPage(WebDriver driver) {
		super(driver);
	}

	private By txt_ListName = By.xpath("//input[@placeholder='List Name']");
	
	private By txt_SelectCustomer = By.xpath("//input[@placeholder='Select Customer']");
	
	private By txt_SelectLocation = By.xpath("//input[@placeholder='Select Location']");
	
	private By txt_SelectFacility = By.xpath("//input[@placeholder='Select Facility']");
	
	private By btn_Cancel = By.xpath("//button[text()=' Cancel ']");
	
	private By btn_Submit = By.xpath("//button[@type='submit']");
	
	@FindBy(xpath="//*[text()=' List added successfully ']")WebElement msg_Success;
	
	
	//Methods
	
	public void set_ListName(String value)
	{
		sendKeys(txt_ListName, value);
	}
	
	public void set_Customer(String value)
	{
		sendKeys(txt_SelectCustomer, value);
	}
	
	public void set_Location(String value)
	{
		sendKeys(txt_SelectLocation, value);
	}
	
	public void set_Facility(String value)
	{
		sendKeys(txt_SelectFacility, value);
	}
	
	public void click_Cancel()
	{
		click(btn_Cancel);
	}
	
	public void click_Submit()
	{
		click(btn_Submit);
	}
	
	public String getSuccessMessage()
	{
		wait.until(ExpectedConditions.visibilityOf(msg_Success));
		return msg_Success.getText();
	}
}
