package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	
	By signin= By.xpath("//a[@class='text-brand-500 hover:text-brand-600 dark:text-brand-400']");
	By QR_click_Bn= By.xpath("//button[contains(@class,'px-5 py-3.5 text-sm bg-brand-500 text-white shadow-theme-xs hover:bg-brand-600 disabled:bg-brand-300')]");
	By 	QR=By.xpath("//canvas[@role='img']");
	
	
	
	//action methods
	public void Signin_bn_displayed()
	{
		driver.findElement(signin).isDisplayed();
	}
	
	public void Signin_bn_enabled()
	{
		driver.findElement(signin).isEnabled();
	}
	
	public void Signin_bn_clicked()
	{
		driver.findElement(signin).click();
	}

	public void QR_bn_displayed()
	{
		driver.findElement(QR_click_Bn).isDisplayed();
	}
	
	public void QR_bn_enabled()
	{
		driver.findElement(QR_click_Bn).isEnabled();
	}
	
	
	public void QR_bn_clicked()
	{
		driver.findElement(QR_click_Bn).click();
	}
	
	public void QR_displayed()
	{
		driver.findElement(QR).isDisplayed();
	}
	
	public void QR_enabled()
	{
		driver.findElement(QR).isEnabled();
	}
	
}
