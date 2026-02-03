package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddNewODPage extends BasePage{

	public AddNewODPage(WebDriver driver) {
		super(driver);
		
	}
	
	
	@FindBy(xpath="//input[@placeholder='Enter Name']")WebElement txt_ODName;
	@FindBy(xpath="//button[text()='Cancel']")WebElement btn_CancelOD;
	@FindBy(xpath="//button[text()='Add']")WebElement btn_AddOD;
	@FindBy(xpath="//span[@class='k-button-icon k-icon k-i-x']")WebElement icon_CancelOD;
	@FindBy(xpath="//button[text()='Submit']")WebElement btn_SubmitOD;
	@FindBy(xpath="//input[@placeholder='Search OD']")WebElement txt_SearchOD;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/edit-2.svg']")WebElement btn_EditOD;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/recert-trash.svg']")WebElement btn_DeleteOD;
	@FindBy(xpath="//span[@class='k-icon k-i-filter']")WebElement nameFilter;
	
	
	public void set_ODName(String value)
	{
		txt_ODName.sendKeys(value);
	}
	
	public void click_CancelOD()
	{
		Click_Element(btn_CancelOD);
	}
	
	public void click_AddOD()
	{
		Click_Element(btn_AddOD);
	}
	
	public void click_IconCancel()
	{
		Click_Element(icon_CancelOD);
	}
	
	public void click_SubmitOD()
	{
		Click_Element(btn_SubmitOD);
	}
	
	public void set_SearchOD(String value)
	{
		txt_SearchOD.sendKeys(value);
	}
	
	public void click_EditOD()
	{
		Click_Element(btn_EditOD);
	}

	public void click_DeleteOD()
	{
		Click_Element(btn_DeleteOD);
	}
	
	public void click_NameFilter()
	{
		Click_Element(nameFilter);
	}
}
