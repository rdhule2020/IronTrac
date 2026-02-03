package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddServicePage extends BasePage{

	public AddServicePage(WebDriver driver) {
		super(driver);
	
	}

	
	@FindBy(xpath="//input[@placeholder='Enter Name']")WebElement txt_ServiceName;
	@FindBy(xpath="//input[@placeholder='Search Service']")WebElement txt_SearchService;
	@FindBy(xpath="//button[text()='Cancel']")WebElement btn_CancelService;
	@FindBy(xpath="//button[text()='Add']")WebElement btn_AddService;
	@FindBy(xpath="//button[text()='Submit']")WebElement btn_SubmitService;
	@FindBy(xpath="//span[@class='k-button-icon k-icon k-i-x']")WebElement icon_cancel;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/edit-2.svg']")WebElement btn_EditService;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/recert-trash.svg']")WebElement btn_DeleteService;
	
	
	public void set_ServiceName(String value)
	{
		txt_ServiceName.sendKeys(value);
	}
	
	public void set_SearchService(String value)
	{
		txt_SearchService.sendKeys(value);
	}
	
	public void click_CancelService()
	{
		Click_Element(btn_CancelService);
	}
	
	public void click_AddService()
	{
		Click_Element(btn_AddService);
	}
	
	public void click_SubmitService()
	{
		Click_Element(btn_SubmitService);
	}
	
	public void click_CancelIcon()
	{
		Click_Element(icon_cancel);
	}
	
	public void click_EditService()
	{
		Click_Element(btn_EditService);
		txt_ServiceName.clear();
	}
	
	public void click_DeleteService()
	{
		Click_Element(btn_DeleteService);
	}
	
}
