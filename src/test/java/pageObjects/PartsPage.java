package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PartsPage extends BasePage{
	
	public PartsPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//span[text()='New Parts']")WebElement btn_AddParts;
	//private By  = By.xpath("");
	
	
	
	public void click_NewParts()
	{
		Click_Element(btn_AddParts);
	}
	}
