package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ListManagerPage extends BasePage {

	public ListManagerPage(WebDriver driver) {
		super(driver);
	}

//	
//	
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
//	
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;

	// WebElement & Methods Section : Scrap Reasons
	@FindBy(xpath = "//span[@class='k-link ng-star-inserted']//span[text()='Scrap Reasons']")
	WebElement tab_ScrapReasons;
	@FindBy(xpath = "//button[@role='button']//span[text()='Add Reason']")
	WebElement btn_AddReason;
	
	@FindBy(xpath="//textarea[@placeholder='Enter Text']")WebElement txt_AddNewReason;
	@FindBy(xpath="//button[text()='Cancel']")WebElement btn_Scrap_cancel;
	@FindBy(xpath="//button[text()=' Submit ']")WebElement btn_Scrap_Sumbit;
	@FindBy(xpath="//*[text()=' Data saved successfully ']")WebElement success_ScrapReasonSaved;
	@FindBy(xpath="//input[@placeholder='Search Scrap Reasons...']")WebElement Search_ScrapReason;
	@FindBy(xpath = "//tbody//tr[1]//td[2]//button[@class='empty-button px-0 k-button k-grid-edit-command k-button-md k-rounded-md k-button-solid-base k-button-solid']")
	WebElement btn_edit_scrapreason;
	@FindBy(xpath="//button[text()=' Update ']")WebElement btn_update;
	
	
	
	public void click_ScrapReasons() {
		wait.until(ExpectedConditions.elementToBeClickable(tab_ScrapReasons)).click();
	}

	public void Click_AddReason() {
		wait.until(ExpectedConditions.elementToBeClickable(btn_AddReason)).click();
	}
	
	public void set_ScrapReason(String value)
	{
		wait.until(ExpectedConditions.elementToBeClickable(txt_AddNewReason)).sendKeys(value);;
	}
	
	public void Click_Scrap_Cancel()
	{
		wait.until(ExpectedConditions.elementToBeClickable(btn_Scrap_cancel)).click();
	}
	
	public void Click_Scrap_Submit()
	{
		wait.until(ExpectedConditions.elementToBeClickable(btn_Scrap_Sumbit)).click();
	}
	
	
	public String get_ScrapAdditionSuccessMessage() {
	    try {
	        wait.until(ExpectedConditions.visibilityOf(success_ScrapReasonSaved));
	        return success_ScrapReasonSaved.getText().trim();
	    } catch (Exception e) {
	        return null;   // message not found
	    }
	}
	
	
	public void Enter_reasonInSearch(String value)
	{
		wait.until(ExpectedConditions.elementToBeClickable(Search_ScrapReason)).sendKeys(value);
		 
	}
	
	
	public void Edit_scrapReason() {
		
		//Actions act = new Actions(driver);
		wait.until(ExpectedConditions.visibilityOf(btn_edit_scrapreason));
		//act.moveToElement(btn_edit_scrapreason).click().perform();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", btn_edit_scrapreason);

	}

	public void set_updatedScrapReason(String value)
	{
		wait.until(ExpectedConditions.elementToBeClickable(txt_AddNewReason)).clear();
		wait.until(ExpectedConditions.elementToBeClickable(txt_AddNewReason)).sendKeys(value);;
	}
	public void Click_Update()
	{
		wait.until(ExpectedConditions.elementToBeClickable(btn_update)).click();;
	}
	
	
//----------------------------------------------------------------------------------------------
	// WebElement & Methods section : Part Categories

//	@FindBy(xpath = "//span[@class='k-link ng-star-inserted']//span[text()='Part Categories']")
//	WebElement tab_PartCategories;
	
	private By tab_partCategories = By.xpath("//span[@class='k-link ng-star-inserted']//span[text()='Part Categories']");

	public void click_PartCategories() {
		//wait.until(ExpectedConditions.elementToBeClickable(tab_PartCategories)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(tab_partCategories)).click();
	}
	
	
}
