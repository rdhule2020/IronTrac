package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddNewEndConnectionSizePage extends BasePage{

	public AddNewEndConnectionSizePage(WebDriver driver) {
		super(driver);
	}

	
	@FindBy(xpath="//input[@placeholder='Enter Name']")WebElement txt_ECSizeName;
	@FindBy(xpath="//button[text()='Cancel']")WebElement btn_CancelECSize;
	@FindBy(xpath="//button[text()='Add']")WebElement btn_AddECSize;
	@FindBy(xpath="//span[@class='k-button-icon k-icon k-i-x']")WebElement icon_CancelECSize;
	@FindBy(xpath="//button[text()='Submit']")WebElement btn_SubmitECSize;
	@FindBy(xpath="//input[@placeholder='Search End Connection Size']")WebElement txt_SearchECSize;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/edit-2.svg']")WebElement btn_EditECSize;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/recert-trash.svg']")WebElement btn_DeleteECSize;
	@FindBy(xpath="//span[@class='k-icon k-i-filter']")WebElement nameFilter;
	
	
	public void set_ECSizeName(String value)
	{
		txt_ECSizeName.sendKeys(value);
	}
	
	public void click_CancelECSize()
	{
		Click_Element(btn_CancelECSize);
	}
	
	public void click_AddECSize()
	{
		Click_Element(btn_AddECSize);
	}
	
	public void click_IconCancel()
	{
		Click_Element(icon_CancelECSize);
	}
	
	public void click_SubmitECSize()
	{
		Click_Element(btn_SubmitECSize);
	}
	
	public void set_SearchECSize(String value)
	{
		txt_SearchECSize.sendKeys(value);
	}
	
	public void click_EditECSize()
	{
		Click_Element(btn_EditECSize);
	}

	public void click_DeleteECSize()
	{
		Click_Element(btn_DeleteECSize);
	}
	
	public void click_NameFilter()
	{
		Click_Element(nameFilter);
	}
}
