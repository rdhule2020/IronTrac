package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddNewLengthPage extends BasePage{
	public AddNewLengthPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@placeholder='Enter Name']")WebElement txt_NameLength;
	@FindBy(xpath="//button[text()='Cancel']")WebElement btn_CancelLength;
	@FindBy(xpath="//button[text()='Add']")WebElement btn_AddLength;
	@FindBy(xpath="//button[text()='Submit']")WebElement btn_SubmitLength;
	@FindBy(xpath="//span[@class='k-button-icon k-icon k-i-x']")WebElement icon_cancel;
	@FindBy(xpath="//input[@placeholder='Search Length']")WebElement txt_SearchLength;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/edit-2.svg']")WebElement btn_EditLength;
	@FindBy(xpath="//tbody//tr[1]//td[2]//img[@src='assets/sgvs/recert-trash.svg']")WebElement btn_DeleteLength;
	
	@FindBy(xpath="//*[text()=' Name  already exists in this Part Category ']")WebElement error_Length;
	@FindBy(xpath="//*[text()=' Data saved successfully ']")WebElement success_Length;
	@FindBy(xpath="//*[text()=' Data removed successfully ']")WebElement msg_deleteSuccess;
	
	
	
	public void set_LengthName(String value)
	{
		wait.until(ExpectedConditions.visibilityOf(txt_NameLength)).sendKeys(value);
	}
	
	public void set_SearchLength(String value)
	{
		wait.until(ExpectedConditions.visibilityOf(txt_SearchLength)).sendKeys(value);
	}
	
	public void click_CancelLength()
	{
		Click_Element(btn_CancelLength);
	}
	
	public void click_AddLength()
	{
		Click_Element(btn_AddLength);
	}
	
	public void click_SubmitLength()
	{
		Click_Element(btn_SubmitLength);
	}
	
	public void click_CancelIcon()
	{
		Click_Element(icon_cancel);
	}
	
	public void click_EditLength()
	{
		Click_Element(btn_EditLength);
		wait.until(ExpectedConditions.visibilityOf(txt_NameLength)).clear();
	}
	
	public void click_DeleteLength()
	{
		Click_Element(btn_DeleteLength);
	}
	
	public String get_ErrorMessage() {
	    wait.until(ExpectedConditions.visibilityOf(error_Length));
	    return error_Length.getText().trim();
	}

	
	public String get_SuccessMessage()
	{
		wait.until(ExpectedConditions.visibilityOf(success_Length));
		return success_Length.getText().trim();
	}
	
	public String get_DeleteSuccessMessage()
	{
		wait.until(ExpectedConditions.visibilityOf(msg_deleteSuccess));
		return msg_deleteSuccess.getText().trim();
	}
}
