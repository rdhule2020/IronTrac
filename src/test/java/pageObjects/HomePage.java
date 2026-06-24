package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//span[@class='fw-bold mx-1 item-label-text text-dark']")
	WebElement drp_App_tester;
	@FindBy(xpath = "//span[text()='Sign Out']")
	WebElement btn_SignOut;

	public void click_AppTester() {
		wait.until(ExpectedConditions.elementToBeClickable(drp_App_tester)).click();
	}

	public void click_SignOut() {
		wait.until(ExpectedConditions.elementToBeClickable(btn_SignOut)).click();
	}

	// Tenant Selection

	@FindBy(xpath = "//span[@title='clear']")
	WebElement remove_tenant;
	@FindBy(xpath = "//span[@class='k-button-icon k-icon k-i-caret-alt-down']")
	WebElement drp_tenants;
	@FindBy(xpath = "//*[@valuefield='TenantId']//input[@role='combobox']")
	WebElement txt_tenantName;
	@FindBy(xpath = "//span[text()=' Customers ']")
	WebElement btn_Customer;

	public void remove_Tenant() {
		wait.until(ExpectedConditions.elementToBeClickable(remove_tenant)).click();
	}

	public void set_Tenant(String value) {
		wait.until(ExpectedConditions.elementToBeClickable(txt_tenantName)).sendKeys(value);
		txt_tenantName.sendKeys(Keys.ENTER);
	}

	public void click_CustomersModule() {
		wait.until(ExpectedConditions.elementToBeClickable(btn_Customer)).click();
	}

	// Menu Options
	
	@FindBy(xpath="//span[text()=' Parts ']")WebElement tab_Parts;
	private By tab_Users = By.xpath("//span[text()=' Users ']");
	private By tab_List = By.xpath("//span[text()=' List ']");
	private By tab_Assets = By.xpath("//span[text()=' Assets ']");
	@FindBy(xpath = "//span[@class=\"nav-menu-item-title ng-star-inserted\"][text()='Settings']")
	WebElement Menu_settings;
	@FindBy(xpath = "//a[@href='/settings/listManager']//span[text()=' List Manager ']")
	WebElement SubModule_ListManager;
	
	private By SubModule_Facilities =By.xpath("//a[@href='/settings/facilities']//span");
	
	
	public void click_Parts()
	{
		Click_Element(tab_Parts);
	}

	public void click_Users()
	{
		click(tab_Users);
	}
	
	public void click_List()
	{
		click(tab_List);
	}
	
	public void click_Assets()
	{
		click(tab_Assets);
	}
	
	public void click_Settings() {
		wait.until(ExpectedConditions.elementToBeClickable(Menu_settings));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", Menu_settings);

	}

	public void click_ListManager() {
		wait.until(ExpectedConditions.elementToBeClickable(SubModule_ListManager));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", SubModule_ListManager);

	}
	
	public void click_Facilities()
	{
		click_ElementByJS(SubModule_Facilities);
	}
	
	
	
	//==========================================
}
