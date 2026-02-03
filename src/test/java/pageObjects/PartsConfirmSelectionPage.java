package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PartsConfirmSelectionPage extends BasePage{

	public PartsConfirmSelectionPage(WebDriver driver) {
		super(driver);
		
	}
private By btn_Submit =By.xpath("//button[text()=' Submit ']");
	
	
	public void click_Submit()
	{
		click(btn_Submit);
	}
}
