package TestCases;



import org.openqa.selenium.By;

import org.testng.annotations.Test;

import BaseTest.BaseTest_Web;
import Page.Report_Page;
import Utils.Date_PickerUtils;
import Utils.DropdownUtils;

public class TC_Report extends BaseTest_Web{

	
	@Test(dependsOnGroups = "reportflow")
	public void TC_RT_001()
	{
		loginmethod_user();
		Report_Page RP=new Report_Page(driver);
		RP.clickReport_BN();
		DropdownUtils.selectvalue(driver, By.id("report"),"Visitors Details");
		DropdownUtils.selectvalue(driver, By.xpath("//input[@id=\"status\"]"),"All Visitors");
		RP.search_bydate();
		Date_PickerUtils.selectDate(driver, "5", "Oct", "2025");
		RP.generate_report();
	}
	
	
	
	
	
}
