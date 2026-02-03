package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddNewPartsPage extends BasePage{
	
	public AddNewPartsPage(WebDriver driver) {
		super(driver);
		
	}
	
	//WebElements
	private By btn_Cancel= By.xpath("//button[text()=' Cancel ']");
	private By btn_Next = By.xpath("//button[text()=' Next ']");
	private By txt_PartNumber = By.xpath("//input[@placeholder='Enter Part Number']");
	private By txt_ExtPartNumber = By.xpath("//input[@placeholder='Enter Ext Part Number']");
	
	
	
	
	@FindBy(xpath="//input[@placeholder='Select Size']//following::*[1]//span")WebElement drp_NominalSize;
	private By txt_NominalSize = By.xpath("//input[@placeholder='Select Size']");
	
	@FindBy(xpath="//input[@placeholder='Select Family']//following::*[1]//span")WebElement drp_Family;
	private By txt_SelectFamily = By.xpath("//input[@placeholder='Select Family']");
	
	@FindBy(xpath="//input[@placeholder='Select Style']//following::*[1]//span")WebElement drp_Style;
	private By txt_SelectStyle = By.xpath("//input[@placeholder='Select Style']");
	
	@FindBy(xpath="//input[@placeholder='Select Manufacturer']//following::*[1]//span")WebElement drp_Manufacturer;
	private By txt_SelectManufacturer = By.xpath("//input[@placeholder='Select Manufacturer']");
	
	@FindBy(xpath="//input[@placeholder='Select Degree']//following::*[1]//span")WebElement drp_Degree;
	private By txt_SelectDegree = By.xpath("//input[@placeholder='Select Degree']");
	
	@FindBy(xpath="//input[@placeholder='Select Length']//following::*[1]//span")WebElement drp_Length;
	private By txt_SelectLength = By.xpath("//input[@placeholder='Select Length']");
	
	@FindBy(xpath="//input[@placeholder='Select Service']//following::*[1]//span")WebElement drp_Service;
	private By txt_SelectService = By.xpath("//input[@placeholder='Select Service']");
	
	@FindBy(xpath="//input[@placeholder='Select CWP']//following::*[1]//span")WebElement drp_CWP;
	private By txt_SelectCWP = By.xpath("//input[@placeholder='Select CWP']");
	
	@FindBy(xpath="//input[@placeholder='Select od']//following::*[1]//span")WebElement drp_OD;
	private By txt_SelectOD = By.xpath("//input[@placeholder='Select od']");
	
	@FindBy(xpath="//input[@placeholder='Select Id']//following::*[1]//span")WebElement drp_ID;
	private By txt_SelectID = By.xpath("//input[@placeholder='Select Id']");
	
	@FindBy(xpath="//div[@class='k-list-content']")List<WebElement> options;

	//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
	
	
	
	//Methods
	
	public void click_Cancel()
	{
		click(btn_Cancel);
	}
	public void click_Next()
	{
		click(btn_Next);
	}
	public void set_PartNumber(String value)
	{
		sendKeys(txt_PartNumber,value);
	}
	public void set_ExtPartNumber(String value)
	{
		sendKeys(txt_ExtPartNumber,value);
	}
	
	public void set_NominalSize(String value)
	{
		sendKeys(txt_NominalSize,value);
	}
	
	public void set_Family(String value)
	{
		sendKeys(txt_SelectFamily,value);
	}
	
	public void set_Style(String value)
	{
		sendKeys(txt_SelectStyle,value);
	}
	
	public void set_Manufacturer(String value)
	{
		sendKeys(txt_SelectManufacturer,value);
	}
	
	public void set_Degree(String value)
	{
		sendKeys(txt_SelectDegree,value);
	}
	
	public void set_Length(String value)
	{
		sendKeys(txt_SelectLength,value);
	}
	
	public void set_Service(String value)
	{
		sendKeys(txt_SelectService,value);
	}
	
	public void set_CWP(String value)
	{
		sendKeys(txt_SelectCWP,value);
	}
	
	public void set_OD(String value)
	{
		sendKeys(txt_SelectOD,value);
	}
	public void set_ID(String value)
	{
		sendKeys(txt_SelectID,value);
	}
	
}
