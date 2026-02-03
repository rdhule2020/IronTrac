package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AssetsPage extends BasePage{

	public AssetsPage(WebDriver driver) {
		super(driver);
	}
	
	private By btn_AddAssets = By.xpath("//span[text()='New Assets']");
	
	
	public void click_AddAssetsButton()
	{
		click(btn_AddAssets);
	}

}
