package TestCases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseTest.BaseTest_Web;
import Page.Notification_Page;
import Utils.Table_Utils;

public class TC_Notification extends BaseTest_Web{

	@Test(dependsOnGroups = "notificationflow")
	public void TC_NT_001()
	{
		loginmethod_user();
		Notification_Page NP=new Notification_Page(driver);
		NP.clickNotification_BN();
		String actualtext=Table_Utils.getCellValue(driver, By.xpath("//tbody[@class='ant-table-tbody']"), 1, 2);
		System.out.println(actualtext);
		Assert.assertTrue(actualtext.contains("jrft nhjhj"));
	}
	
	
	
	
}
