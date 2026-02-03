package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddNewAssetsPage extends BasePage{

	public AddNewAssetsPage(WebDriver driver) {
		super(driver);
	}

	private By btn_Cancel = By.xpath("//button[text()=' Cancel ']");
	
	private By btn_Next = By.xpath("//button[text()=' Next ']");
	
	private By txt_SelectCustomer = By.xpath("//input[@placeholder='Select Customer']");
	
	private By txt_SelectLocation = By.xpath("//input[@placeholder='Select Location']");
	
	private By txt_SelectContainer = By.xpath("//input[@placeholder='Select Container']");
	
	private By date_BornOnDate = By.xpath("//input[@id='datepicker-24']");
	
	private By date_InServiceDate = By.xpath("//input[@id='datepicker-25']");
	
	private By txt_SerialNumber = By.xpath("//textarea[@placeholder='Add Serial Number']");
	
	private By txt_AltSerialNumber = By.xpath("//input[@placeholder='Add Alt Serial Number']");
	
	private By txt_AssetNumber =By.xpath("//input[@placeholder='Add Asset Number']");
	
	
	//Methods
	
	public void click_Cancel()
	{
		click(btn_Cancel);
	}
	
	public void click_Next()
	{
		click(btn_Next);
	}
	
	public void set_Customer(String value)
	{
		wait.until(ExpectedConditions.visibilityOfElementLocated(txt_SelectLocation));
		sendKeys(txt_SelectCustomer,value);
	}
	
	public void set_Location(String value)
	{
		
	}
	
	public void set_Container(String value)
	{
		sendKeys(txt_SelectContainer,value);
	}
	
	public void set_InServiceDate(String value)
	{
		sendKeys(date_InServiceDate, value);
	}
	
	public void set_SerialNumber(String value)
	{
		sendKeys(txt_SerialNumber,value);
	}
	
	public void set_AltSerialNumber(String value)
	{
		sendKeys(txt_AltSerialNumber,value);
	}
	
	public void set_AssetNumber(String value)
	{
		sendKeys(txt_AssetNumber, value);
	}
	
	
	//Part Selection
	private By partRow = By.xpath("//tbody//tr[1]");
	
	
	public void Selet_Part()
	{
		click(partRow);
	}
	
	
	//Confirm Seletion
	
	private By btn_submit = By.xpath("//button[text()=' Submit ']");
	
	@FindBy(xpath="//div[text()=' Asset added successfully ']")WebElement msg_AssetSuccess;
	public void click_Submit()
	{
		click(btn_submit);
	}
	
	public String getSuccessMessage()
	{
		wait.until(ExpectedConditions.visibilityOf(msg_AssetSuccess));
		return msg_AssetSuccess.getText();
	}
}
