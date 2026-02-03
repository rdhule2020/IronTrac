package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddNewNominalSizePage extends BasePage{

	public AddNewNominalSizePage(WebDriver driver) {
		super(driver);
		
	}
	
	
	@FindBy(xpath="//input[@placeholder='Enter Name']")WebElement txt_NameNS;
	@FindBy(xpath="//button[@class='btn cancel-button button-width button-height me-2']")WebElement btn_CancelNS;
	@FindBy(xpath="//button[@class='btn btn-primary add-new-button button-width button-height']")WebElement btn_AddtNS;
	@FindBy(xpath="//input[@placeholder='Search Nominal Size']")WebElement txt_Search;
	//@FindBy(xpath="")
	
	
	public void set_NameNS(String value)
	{
		txt_NameNS.sendKeys(value);	
	}
	
	public void Click_CancelNS()
	{
		Click_Element(btn_CancelNS);
	}
	
	public void Click_ADDNS()
	{
		Click_Element(btn_AddtNS);
	}
	
	public void searchNS(String value)
	{
		txt_Search.sendKeys(value);
	}
	

}
