package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CustomerDetailsPage extends BasePage{

	public CustomerDetailsPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//span[text()='Locations']")WebElement tab_locations;
	@FindBy(xpath="//span[text()='Containers']")WebElement tab_Container;

	@FindBy(xpath="//span[text()='Service Levels']")WebElement tab_ServiceLevels;
	@FindBy(xpath="//span[text()='Color Band']")WebElement tab_colorBand;
	@FindBy(xpath="//span[text()='Users']")WebElement tab_Users;
	//private By tab_Users = By.xpath("//span[text()='Users']");
	
	
	public void click_Tab_Locations()
	{
		wait.until(ExpectedConditions.elementToBeClickable(tab_locations));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", tab_locations);
		tab_locations.click();
	}

	public void click_Tab_Containers()
	{
		wait.until(ExpectedConditions.elementToBeClickable(tab_Container));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", tab_Container);
		tab_Container.click();
	}
	
	
	
	public void click_Tab_ServiceLevels()
	{
		wait.until(ExpectedConditions.elementToBeClickable(tab_ServiceLevels));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", tab_ServiceLevels);
		tab_ServiceLevels.click();
	}

	public void click_Tab_ColorBand()
	{
		wait.until(ExpectedConditions.elementToBeClickable(tab_colorBand));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", tab_colorBand);
		tab_colorBand.click();
	}

	public void click_Tab_Users()
	{
		wait.until(ExpectedConditions.elementToBeClickable(tab_Users));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", tab_Users);
		tab_Users.click();
	}
//	
//	
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
	
}
