package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CreateAppointmentPage extends BasePage{

	public CreateAppointmentPage(WebDriver driver) {
		super(driver);
	}
	
	
	By createappointmentTitle=By.xpath("//h1[normalize-space()='Create the Appointment']");
	By upload=By.xpath("//span[@aria-label='upload']//*[name()='svg']");
	By FirstName=By.id("firstName");
	By LastName=By.id("lastName");
	By Email=By.id("email");
	By ContactNumber=By.id("contactNumber");
	By PurposeofVisit=By.id("purposeDetails");
	By CheckInDateandTime=By.id("checkInDateAndTime");
	By Cancel=By.xpath("//span[normalize-space()='Cancel']");
	By CreateAppointment=By.cssSelector("button[type='submit'] span");
	By BacktoHome=By.xpath("//a[normalize-space()='Back to Home']");
	
	
	
	//Action methods
	public void createappointment(String FirstName1,String LastName1,String Email1,String ContactNumber1,String PurposeofVisit1,String CheckInDateandTime1)
	{
		driver.findElement(FirstName).sendKeys(FirstName1);
		driver.findElement(LastName).sendKeys(LastName1);
		driver.findElement(Email).sendKeys(Email1);
		driver.findElement(ContactNumber).sendKeys(ContactNumber1);
		driver.findElement(PurposeofVisit).sendKeys(PurposeofVisit1);
		driver.findElement(CheckInDateandTime).sendKeys(CheckInDateandTime1);
	}
	

}
