package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Report_Page extends BasePage{

	public Report_Page(WebDriver driver) {
		super(driver);
	}

	By Report_BN=By.xpath("//span[normalize-space()='Reports']");
	By Date_RB=By.xpath("//span[normalize-space()='Date']");
	By Month_RB=By.xpath("//span[normalize-space()='Month']");
	By Year_RB=By.xpath("//span[normalize-space()='Year']");
	By Generate=By.xpath("//button[@type='submit']");
	By print=By.xpath("//span[@aria-label=\"printer\"]");
	By Export=By.xpath("//span[text()='Export']");
	By viewPDF=By.xpath("//span[text()='View PDF']");

	

	public void clickReport_BN()
	{
		driver.findElement(Report_BN).click();
	}
	
	public void search_bydate()
	{
		driver.findElement(Date_RB).click();
	}
	
	public void search_bymonth()
	{
		driver.findElement(Month_RB).click();
	}
	
	public void search_byyear()
	{
		driver.findElement(Year_RB).click();
	}
	
	public void generate_report()
	{
		driver.findElement(Generate).click();
	}
	
	
}
