package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddNewManufacturerPage extends BasePage{

	public AddNewManufacturerPage(WebDriver driver) {
		super(driver);
	}

	
	@FindBy(xpath="//input[@placeholder='Enter Name']")WebElement txt_MFName;
	@FindBy(xpath="//button[text()='Add']")WebElement btn_AddMF;
	@FindBy(xpath="//button[text()='Cancel']")WebElement btn_CancalMF;
	
	@FindBy(xpath="//button[text()='Submit']")WebElement btn_SubmitMF;
	
	@FindBy(xpath="//input[@placeholder='Search Manufacturer']")WebElement searchMF;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/edit-2.svg']")WebElement btn_edit_MF;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/recert-trash.svg']")WebElement btn_deleteMF;
	
	
	public void set_MFName(String value)
	{
		txt_MFName.sendKeys(value);
	}
	
	public void click_AddMF()
	{
		Click_Element(btn_AddMF);
	}
	public void click_CancelMF()
	{
		Click_Element(btn_CancalMF);
	}
	public void click_SubmitMF()
	{
		Click_Element(btn_SubmitMF);
	}
	
	public void set_SearchMF(String value)
	{
		wait.until(ExpectedConditions.visibilityOf(searchMF)).sendKeys(value);
	}
	
	public void click_EditMF()
	{
		Click_Element(btn_edit_MF);
	}
	
	public void click_DeleteMF()
	{
		Click_Element(btn_deleteMF);
	}
	
}
