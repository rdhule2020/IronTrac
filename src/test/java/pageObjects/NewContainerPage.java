package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class NewContainerPage extends BasePage{

	public NewContainerPage(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath="//span[text()='New Container']")WebElement btn_NewContainer;
	@FindBy(xpath="//input[@placeholder='Enter Container Name']")WebElement txt_ContainerName;
	@FindBy(xpath="//button[@class='btn cancel-button button-width button-height']")WebElement btn_Cancel;
	@FindBy(xpath="//button[@class='btn btn-primary loader-padding add-new-button button-width button-height']")WebElement btn_submit;
	@FindBy(xpath="//*[text()=' Name already exists ']")WebElement msg_error;
	
	public void click_New_Container()
	{
		wait.until(ExpectedConditions.elementToBeClickable(btn_NewContainer));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", btn_NewContainer);
		//Click_ElementByJS(btn_NewContainer);
	}
	
	public void set_ContainerName(String value)
	{
	//	wait.until(ExpectedConditions.elementToBeClickable(txt_ContainerName));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", txt_ContainerName);
		txt_ContainerName.sendKeys(value);
		
	}
	
	public String get_ErrorMsg()
	{
		try {
			return msg_error.getText();
		}catch(Exception e) {
			return e.getMessage();
		}
	}
	
	public void click_cancel()
	{
		Click_Element(btn_Cancel);
	}
	
	public void click_submit()
	{
		Click_Element(btn_submit);
	}
}
