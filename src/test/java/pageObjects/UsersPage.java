package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UsersPage extends BasePage {

	public UsersPage(WebDriver driver) {
		super(driver);
	}

	private By btn_NewUser = By.xpath("//span[text()='New User']");
	private By txtFirstName = By.xpath("//input[@placeholder='Enter First Name']");
	private By txtLastName = By.xpath("//input[@placeholder='Enter Last Name']");
	private By txtEmail = By.xpath("//input[@placeholder='Enter Email']");
	private By txtPhone = By.xpath("//input[@aria-placeholder='(999) 000-0000']");
	private By drpRole = By.xpath(
			"//input[@placeholder='Select Role']//following::*//span[@class='k-button-icon k-icon k-i-caret-alt-down']");
	@FindBy(xpath = "//input[@placeholder='Select Role']")
	WebElement drp_SelectRole;
	@FindBy(xpath = "//div[@class='k-list-content']//ul//li")
	List<WebElement> Role_options;
	@FindBy(xpath = "//input[@placeholder='Select Facility']")
	WebElement drp_SelectFacility;
	@FindBy(xpath = "//div[@class='k-list-content']//ul//li")
	List<WebElement> Facility_options;
	private By btnSelectFacility = By.xpath("//span[text()=' Select Facility ']");
	@FindBy(xpath = "//input[@formcontrolname='IsTechnician']")
	WebElement checkbox_IsTechnician;

	private By btn_Cancel = By.xpath("//button[text()=' Cancel ']");
	private By btn_Submit = By.xpath("//button[text()=' Submit ']");
	
	// Method

	public void click_NewUser()
	{
		click(btn_NewUser);
	}
	public void set_FirstName(String value) {
		sendKeys(txtFirstName, value);
	}

	public void set_LastName(String value) {
		sendKeys(txtLastName, value);
	}

	public void set_txtEmail(String value) {
		sendKeys(txtEmail, value);
	}

	public void set_Phone(String value) {
		sendKeys(txtPhone, value);
	}

	public void SelectRole() {
		drp_SelectRole.sendKeys("Admin");
	}

	public void SelectFacility() {
		
	}

	public void check_IsTechnician() {
		checkbox_IsTechnician.click();
	}
	
	public void click_Cancel()
	{
		click(btn_Cancel);
	}
	
	public void click_Submit()
	{
		click(btn_Submit);
	}

}
