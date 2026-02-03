package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddNewStylePage extends BasePage{

	public AddNewStylePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//input[@placeholder='Enter Name']")WebElement txt_StyleName;
	@FindBy(xpath="//button[text()='Cancel']")WebElement btn_Cancel;
	@FindBy(xpath="//button[text()='Add']")WebElement btn_Add;
	@FindBy(xpath="//input[@placeholder='Search Style']")WebElement txt_search;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/edit-2.svg']")WebElement btn_Edit;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/recert-trash.svg']")WebElement btn_Delete;
	@FindBy(xpath="//button[text()='Submit']")WebElement btn_submit;
	
	public void set_StyleName(String value)
	{
		wait.until(ExpectedConditions.elementToBeClickable(txt_StyleName)).sendKeys(value);
	}
	
	public void click_CancelStyle()
	{
		Click_Element(btn_Cancel);
	}
	
	public void click_Add()
	{
		Click_Element(btn_Add);
	}
	
	public void Enter_StyleInSearch(String value)
	{
		wait.until(ExpectedConditions.elementToBeClickable(txt_search)).sendKeys(value);
	}
	
	public void Click_Edit()
	{
		Click_Element(btn_Edit);
	}
	public void click_Submit()
	{
		Click_Element(btn_submit);
	}
	
	public void Click_Delete()
	{
		Click_Element(btn_Delete);
	}
	
	
}
