package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddEndConnectionPage extends BasePage{

	public AddEndConnectionPage(WebDriver driver) {
		super(driver);
	}

	
	@FindBy(xpath="//input[@placeholder='Enter Name']")WebElement txt_EndConnectionName;
	@FindBy(xpath="//button[text()='Cancel']")WebElement btn_CancelEndConnection;
	@FindBy(xpath="//button[text()='Add']")WebElement btn_AddEndConnection;
	@FindBy(xpath="//span[@class='k-button-icon k-icon k-i-x']")WebElement icon_CancelEndConnection;
	@FindBy(xpath="//button[text()='Submit']")WebElement btn_SubmitEndConnection;
	@FindBy(xpath="//input[@placeholder='Search End Connection']")WebElement txt_SearchEndConnection;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/edit-2.svg']")WebElement btn_EditEndConnection;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/recert-trash.svg']")WebElement btn_DeleteEndConnection;
	@FindBy(xpath="//span[@class='k-icon k-i-filter']")WebElement nameFilter;
	
	
	public void set_EndConnectionName(String value)
	{
		txt_EndConnectionName.sendKeys(value);
	}
	
	public void click_CancelEndConnection()
	{
		Click_Element(btn_CancelEndConnection);
	}
	
	public void click_AddEndConnection()
	{
		Click_Element(btn_AddEndConnection);
	}
	
	public void click_IconCancel()
	{
		Click_Element(icon_CancelEndConnection);
	}
	
	public void click_SubmitEndConnection()
	{
		Click_Element(btn_SubmitEndConnection);
	}
	
	public void set_SearchEndConnection(String value)
	{
		txt_SearchEndConnection.sendKeys(value);
	}
	
	public void click_EditEndConnection()
	{
		Click_ElementByJS(btn_EditEndConnection);
	}

	public void click_DeleteEndConnection()
	{
		Click_Element(btn_DeleteEndConnection);
	}
	
	public void click_NameFilter()
	{
		Click_Element(nameFilter);
	}

}
