package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddNewDegreePage extends BasePage{
	public AddNewDegreePage(WebDriver driver)
	{
		super(driver);
	}
	
	
	@FindBy(xpath="//input[@placeholder='Enter Name']")WebElement txt_Name;
	@FindBy(xpath="//button[text()='Cancel']")WebElement btn_CancelDegree;
	@FindBy(xpath="//button[text()='Add']")WebElement btn_AddDegree;
	@FindBy(xpath="//input[@placeholder='Search Degree']")WebElement txt_searchDegree;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/edit-2.svg']")WebElement btn_EditDegree;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/recert-trash.svg']")WebElement btn_DeleteDegree;
	@FindBy(xpath="//button[text()='Submit']")WebElement btn_SubmitDegree;
	@FindBy(xpath="//span[@class='k-button-icon k-icon k-i-x']")WebElement icon_CancelDegree;
	
	
	
	public void set_DegreeName(String value)
	{
		txt_Name.sendKeys(value);
	}
	
	public void click_CancelDegree()
	{
		Click_Element(btn_CancelDegree);
	}
	public void click_AddDegree()
	{
		Click_Element(btn_AddDegree);
	}
	public void set_SearchDegree(String value)
	{
		txt_searchDegree.sendKeys(value);
	}
	public void click_EditDegree()
	{
		Click_Element(btn_EditDegree);
		txt_Name.clear();
	}
	public void click_DeleteDegree()
	{
		Click_Element(btn_DeleteDegree);
	}
	public void click_SubmitDegree()
	{
		Click_Element(btn_SubmitDegree);
	}
	public void click_IconCancel()
	{
		Click_Element(icon_CancelDegree);
	}
	
	
}
