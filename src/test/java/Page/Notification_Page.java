package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Notification_Page extends BasePage{

	public Notification_Page(WebDriver driver) {
		super(driver);
	}

	
	By Notification_BN=By.xpath("//span[normalize-space()='Notifications']");
	
	
	public void clickNotification_BN()
	{
		driver.findElement(Notification_BN).click();
	}
	
	
	
	
}
