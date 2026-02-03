package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddNewIDPage extends BasePage{

	public AddNewIDPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//input[@placeholder='Enter Name']")WebElement txt_IDName;
	@FindBy(xpath="//button[text()='Cancel']")WebElement btn_CancelID;
	@FindBy(xpath="//button[text()='Add']")WebElement btn_AddID;
	@FindBy(xpath="//span[@class='k-button-icon k-icon k-i-x']")WebElement icon_CancelID;
	@FindBy(xpath="//button[text()='Submit']")WebElement btn_SubmitID;
	@FindBy(xpath="//input[@placeholder='Search ID']")WebElement txt_SearchID;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/edit-2.svg']")WebElement btn_EditID;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/recert-trash.svg']")WebElement btn_DeleteID;
	@FindBy(xpath="//span[@class='k-icon k-i-filter']")WebElement nameFilter;
	
	
	public void set_IDName(String value)
	{
		txt_IDName.sendKeys(value);
	}
	
	public void click_CancelID()
	{
		Click_Element(btn_CancelID);
	}
	
	public void click_AddID()
	{
		Click_Element(btn_AddID);
	}
	
	public void click_IconCancel()
	{
		Click_Element(icon_CancelID);
	}
	
	public void click_SubmitID()
	{
		Click_Element(btn_SubmitID);
	}
	
	public void set_SearchID(String value)
	{
		txt_SearchID.sendKeys(value);
	}
	
	public void click_EditID()
	{
		Click_Element(btn_EditID);
	}

	public void click_DeleteID()
	{
		Click_Element(btn_DeleteID);
	}
	
	public void click_NameFilter()
	{
		Click_Element(nameFilter);
	}
}
