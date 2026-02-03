package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}

	@FindBy(xpath="//p[text()='Log in to IronTrac to continue to IronTrac.']")WebElement LoginMessage;
	@FindBy(xpath="//input[@id='username']")WebElement txt_username;
	@FindBy(xpath="//button[@type='submit']")WebElement btn_submit;
	@FindBy(xpath="//input[@id='password']")WebElement txt_password;
	@FindBy(xpath="//button[text()='Continue']")WebElement btn_Continue;
	@FindBy(xpath="//span[@id='error-element-password']")WebElement msg_Wrongcredentials;
	@FindBy(xpath="//a[@data-link-name='edit-username']")WebElement btn_Edit;

	
	public String get_LoginMessage() {
		try {
			return LoginMessage.getText();
		} catch (Exception e) {
			return (e.getMessage());
		}
	}
	
	public void setUsername(String value)
	{
		wait.until(ExpectedConditions.elementToBeClickable(txt_username)).sendKeys(value);
	}
	
	public void click_Submit()
	{
		wait.until(ExpectedConditions.elementToBeClickable(btn_submit)).click();
	}
	
	public void setPassword(String value)
	{
		wait.until(ExpectedConditions.elementToBeClickable(txt_password)).sendKeys(value);
	}
	
	public void click_Continue()
	{
		wait.until(ExpectedConditions.elementToBeClickable(btn_Continue)).click();
	}
	
	public String get_ErrorMessage() {
		try {
			return msg_Wrongcredentials.getText();
		} catch (Exception e) {
			return (e.getMessage());
		}
	}
	
	public void click_Edit()
	{
		wait.until(ExpectedConditions.elementToBeClickable(btn_Edit)).click();
	}
	public void clear_Username()
	{
		txt_username.clear();
	}
}
