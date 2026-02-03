package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddNewCWPPage extends BasePage{

	public AddNewCWPPage(WebDriver driver) {
		super(driver);
	}

	
	@FindBy(xpath="//input[@placeholder='Enter Name']")WebElement txt_CWPName;
	@FindBy(xpath="//button[text()='Cancel']")WebElement btn_CancelCWP;
	@FindBy(xpath="//button[text()='Add']")WebElement btn_AddCWP;
	@FindBy(xpath="//span[@class='k-button-icon k-icon k-i-x']")WebElement icon_CancelCWP;
	@FindBy(xpath="//button[text()='Submit']")WebElement btn_SubmitCWP;
	@FindBy(xpath="//input[@placeholder='Search CWP']")WebElement txt_SearchCWP;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/edit-2.svg']")WebElement btn_EditCWP;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/recert-trash.svg']")WebElement btn_DeleteCWP;
	@FindBy(xpath="//span[@class='k-icon k-i-filter']")WebElement nameFilter;
	
	
	public void set_CWPName(String value)
	{
		txt_CWPName.sendKeys(value);
	}
	
	public void click_CancelCWP()
	{
		Click_Element(btn_CancelCWP);
	}
	
	public void click_AddCWP()
	{
		Click_Element(btn_AddCWP);
	}
	
	public void click_IconCancel()
	{
		Click_Element(icon_CancelCWP);
	}
	
	public void click_SubmitCWP()
	{
		Click_Element(btn_SubmitCWP);
	}
	
	public void set_SearchCWP(String value)
	{
		txt_SearchCWP.sendKeys(value);
	}
	
	public void click_EditCWP()
	{
		Click_ElementByJS(btn_EditCWP);
	}

	public void click_DeleteCWP()
	{
		Click_ElementByJS(btn_DeleteCWP);
	}
	
	public void click_NameFilter()
	{
		Click_ElementByJS(nameFilter);
	}
}
