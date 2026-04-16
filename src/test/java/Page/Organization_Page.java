package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Organization_Page extends BasePage{
	
	

	public Organization_Page(WebDriver driver) {
		super(driver);
	}

 
	By ApplicationMenuIcon=By.xpath("//button[@aria-label='Toggle Sidebar']//*[name()='svg']");
	By ProductAdmindropdown=By.xpath("//span[@class='block mr-1 font-medium text-theme-sm']");
	By HomeArrowIcon=By.xpath("//a[@class='inline-flex items-center gap-1.5 text-sm text-gray-500 dark:text-gray-400']");
	By Organization_slider=By.xpath("//span[normalize-space()='Organization']");
	By Editprofile=By.xpath("//a[normalize-space()='Edit profile']");
	By Accountsettings=By.xpath("//a[normalize-space()='Account settings']");
	By Support=By.xpath("//a[normalize-space()='Support']");
	By Signout=By.xpath("//div[contains(@class,'flex items-center gap-3 px-3 py-2 mt-3 font-medium text-gray-700 rounded-lg group text-theme-sm hover:bg-gray-100 hover:text-gray-700 dark:text-gray-400 dark:hover:bg-white/5 dark:hover:text-gray-300')]");
	By create_organization_button = By.xpath("//div[1]/div/div[2]/div[1]/button");
	By organizationname = By.id("organizationName");
	By firstName = By.id("firstName");
	By lastName = By.id("lastName");
	By email= By.id("email");
	By contactNumber= By.id("contactNumber");
	By address= By.id("address");
	By uploadimage=By.xpath("//input[@type=\"file\"]");
	By submit=By.xpath("//button[@type=\"submit\"]");
	By logout_popup=By.xpath("//div[@role='status']");
	By create_popup=By.xpath("//div[@role='status']");
	
	//action method
	
	
	public String popup_msg()
	{
		return driver.findElement(logout_popup).getText();
	}
	
	public void click_ProductAdmindropdown()
	{
		driver.findElement(ProductAdmindropdown).click();
	}
	
	public void click_editProfile_button()
	{
		driver.findElement(Editprofile).click();
	}
	
	public void click_Accountsettings()
	{
		driver.findElement(Accountsettings).click();
	}
	
	public void click_Support()
	{
		driver.findElement(Support).click();
	}
	
	public void click_HomeArrowIcon()
	{
		driver.findElement(HomeArrowIcon).click();
	}
	
	public void click_CreateOrganization()
	{
		driver.findElement(create_organization_button).click();
	}
	
	public void imageupload()
	{
		String file="C:\\Users\\HP\\eclipse-workspace\\VMS_project\\Test_Data\\test.png";
		driver.findElement(uploadimage).sendKeys(file);
	}
	
	public void clicksubmit()
	{
		driver.findElement(submit).click();
	}
	
	public String validation_create_organization()
	{
		return driver.findElement(create_popup).getText();
	}
	

	public void fillingform(String Organizationname, String firstName1, String lastname1,String email1,String contactNumber1,String address1)
	{
		driver.findElement(organizationname).sendKeys(Organizationname);
		driver.findElement(firstName).sendKeys(firstName1);
		driver.findElement(lastName).sendKeys(lastname1);
		driver.findElement(email).sendKeys(email1);
		driver.findElement(contactNumber).sendKeys(contactNumber1);
		driver.findElement(address).sendKeys(address1);
	}
	
	
}
