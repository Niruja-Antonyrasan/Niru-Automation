package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Signin_Page extends BasePage{
	
	public Signin_Page(WebDriver driver) {
		super(driver);
	}

	By signinTitle=By.xpath("//h1[normalize-space()='Sign In']");
	By email= By.id("email");
	By password= By.xpath("//input[@placeholder='Enter your password']");
	By submit= By.xpath("//button[@type='submit']");
	By BackToDashboard= By.xpath("//a[@class='inline-flex items-center text-sm text-gray-500 transition-colors hover:text-gray-700 dark:text-gray-400 dark:hover:text-gray-300']");
	By safepass= By.xpath("//div[@class='text-white text-[28px] font-bold']");
	By validation_for_email= By.id("email_help");
	By validation_for_password= By.id("password_help");
	By login_popup=By.xpath("//div[@role='status']");
	
	
	//action method
	public void Email_fd_displayed()
	{
		driver.findElement(email);
	}
	
	public void Email_fd_enabled()
	{
		driver.findElement(email).isEnabled();
	}
	
	public void Password_fd_displayed()
	{
		driver.findElement(password).isDisplayed();
	}
	
	public void Password_fd_enabled()
	{
		driver.findElement(password).isEnabled();
	}
	
	public void Login(String email1,String password1)
	{
		driver.findElement(email).sendKeys(email1);
		driver.findElement(password).sendKeys(password1);
		driver.findElement(submit).click();
	}
	
	public void BackToDashboard_bn_displayed()
	{
		driver.findElement(BackToDashboard).isDisplayed();
	}
	
	public void BackToDashboard_bn_enabled()
	{
		driver.findElement(BackToDashboard).isEnabled();
	}
	
	public void click_BackToDashboard_bn()
	{
		driver.findElement(BackToDashboard).click();
	}
	
	public void safepass_displayed()
	{
		driver.findElement(safepass).isDisplayed();
	}

	public String validationgetting_email()
	{
		return driver.findElement(validation_for_email).getText();
	}
	
	public String validationgetting_password()
	{
		return driver.findElement(validation_for_password).getText();
	}
	
	public String popup_msg()
	{
		return driver.findElement(login_popup).getText();
	}
	
	
}
