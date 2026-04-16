package TestCases;


import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.time.Duration;


import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseTest.BaseTest_Web;
import Page.HomePage;

@Listeners(Utils.ExtentReportManager.class)
public class TC_HomePage extends BaseTest_Web {

	@Test(priority = 1, description = "Visible signin button")
	public void TC_signin_bn001() {

		try {
		signin();
		HomePage HP = new HomePage(driver);
		HP.Signin_bn_displayed();
		HP.Signin_bn_enabled();
		HP.Signin_bn_clicked();
		
		
		By submit = By.xpath("//button[@type='submit']");
		waitForElement(submit);
		String currenturl = driver.getCurrentUrl();
		System.out.println(currenturl);
		String ExpectedURL = "http://192.168.1.100:3001/signin";
		AssertJUnit.assertEquals(currenturl, ExpectedURL);
		}
		catch (Exception e)
		{
			AssertJUnit.fail();
		}
		
	}

	@Test(priority = 2)
	public void TC_QR_bn002() {
		
		
		try {
		
		signin();
		HomePage HP = new HomePage(driver);
		HP.QR_bn_displayed();
		HP.QR_bn_enabled();
		HP.QR_bn_clicked();
		By CreatetheAppointment = By.xpath("//div[@class='mb-5 sm:mb-4']");
		waitForElement(CreatetheAppointment);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String currenturl = driver.getCurrentUrl();
		System.out.println(currenturl);
		String ExpectedURL = "http://192.168.1.100:3001/invicta/org/10/visiter-register";
		AssertJUnit.assertEquals(currenturl, ExpectedURL);
		}
		catch(Exception e)
		{
			logger.error("test got failed");
			logger.debug("Debug logs");
			AssertJUnit.fail();
		}
	}

	@Test
	public void TC_QR_003() {
		
		signin();
		HomePage HP = new HomePage(driver);
		HP.QR_displayed();
		HP.QR_enabled();
	}

}
