package TestCases;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import BaseTest.BaseTest_Web;
import Page.Designation_Page;
import Utils.DropdownUtils;
import Utils.ExcelDataGettingForTestcaseID;
import Utils.Validation_GettingUtils;

public class TC_Designation extends BaseTest_Web{

	@Test
	public void CreateDesignation() throws IOException
	{
		loginmethod_user();
		Designation_Page DP=new Designation_Page(driver);
		DP.clickEmployeeDropdown();
		DP.clickDesignationBN();
		DP.clickCreateDesignationBN();
		ExcelDataGettingForTestcaseID.loadExcel("Employee");
		List<String> Data=ExcelDataGettingForTestcaseID.getRowData("TC-DS-001");
		DropdownUtils.clickAndSelectFromDropdown(driver, By.xpath("//div[@class=\"ant-select-selection-overflow\"]"), By.xpath("//div[@class=\"ant-select-item-option-content\"]"), Data.get(1));
		DP.FillOREdit_Designation(Data.get(0), "");
		DP.ClickCreate_Bn();
		Validation_GettingUtils.ValidationMessage(driver);
	}
	
	
	
}
