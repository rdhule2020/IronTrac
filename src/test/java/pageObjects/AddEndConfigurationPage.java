package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddEndConfigurationPage extends BasePage{

	public AddEndConfigurationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}




	@FindBy(xpath="//input[@placeholder='Enter Name']")WebElement txt_EndConfigurationName;
	@FindBy(xpath="//button[text()='Cancel']")WebElement btn_CancelEndConfiguration;
	@FindBy(xpath="//button[text()='Add']")WebElement btn_AddEndConfiguration;
	@FindBy(xpath="//span[@class='k-button-icon k-icon k-i-x']")WebElement icon_CancelEndConfiguration;
	@FindBy(xpath="//button[text()='Submit']")WebElement btn_SubmitEndConfiguration;
	@FindBy(xpath="//input[@placeholder='Search End Configuration']")WebElement txt_SearchEndConfiguration;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/edit-2.svg']")WebElement btn_EditEndConfiguration;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/recert-trash.svg']")WebElement btn_DeleteEndConfiguration;
	@FindBy(xpath="//span[@class='k-icon k-i-filter']")WebElement nameFilter;
	
	
	public void set_EndConfigurationName(String value)
	{
		txt_EndConfigurationName.sendKeys(value);
	}
	
	public void click_CancelEndConfiguration()
	{
		Click_Element(btn_CancelEndConfiguration);
	}
	
	public void click_AddEndConfiguration()
	{
		Click_Element(btn_AddEndConfiguration);
	}
	
	public void click_IconCancel()
	{
		Click_Element(icon_CancelEndConfiguration);
	}
	
	public void click_SubmitEndConfiguration()
	{
		Click_Element(btn_SubmitEndConfiguration);
	}
	
	public void set_SearchEndConfiguration(String value)
	{
		txt_SearchEndConfiguration.sendKeys(value);
	}
	
	public void click_EditEndConfiguration()
	{
		Click_ElementByJS(btn_EditEndConfiguration);
	}

	public void click_DeleteEndConfiguration()
	{
		Click_Element(btn_DeleteEndConfiguration);
	}
	
	public void click_NameFilter()
	{
		Click_Element(nameFilter);
	}

}
