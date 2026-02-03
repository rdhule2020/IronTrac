package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PartsEndConfigurationsPage extends BasePage{

	public PartsEndConfigurationsPage(WebDriver driver) {
		super(driver);
	}
		
	private By btn_next =By.xpath("//button[text()=' Next ']");
	
	
	public void click_Next()
	{
		click(btn_next);
	}
}
