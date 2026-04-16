package TestCases;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseTest.BaseTest_Web;
import Page.Department;
import Utils.ExcelDataGettingForTestcaseID;
import Utils.PaginationUtils;
import Utils.SrollingUtils;
import Utils.Table_Utils;
import Utils.Validation_GettingUtils;

@Listeners(Utils.ExtentReportManager.class)
public class TC_Department extends BaseTest_Web{

	@Test
	public void DT_001() throws IOException
	{
		loginmethod_user();
		Department dm=new Department(driver);
		dm.ClickDepartment();
		dm.ClickCreateDepartment();
		ExcelDataGettingForTestcaseID.loadExcel("Employee");
		List<String> Data=ExcelDataGettingForTestcaseID.getRowData("TC-DP-002");
		dm.FillOREdit_Department(Data.get(0),Data.get(1));
		dm.Click_Submit();
		Validation_GettingUtils.ValidationMessage(driver);
		SrollingUtils.ScrollToElement(driver, By.xpath("//tr[@class='ant-table-row ant-table-row-level-0']"));
		PaginationUtils.searchTableWithPagination(driver, By.xpath("//tr[@class='ant-table-row ant-table-row-level-0']"), By.xpath("//button[@class=\"ant-pagination-item-link\"]"), Data.get(0));

	}
	
	@Test
	public void DT_002() {
		loginmethod_user();
		Department dm = new Department(driver);
		dm.ClickDepartment();
		String cellValue=Table_Utils.getCellValue(driver,By.xpath("//tbody[@class=\"ant-table-tbody\"]") , 2, 1);
		System.out.println("Cell Value: " + cellValue);
	}
	
	@Test
	public void DT_003() 
	{
		loginmethod_user();
		Department dm = new Department(driver);
		dm.ClickDepartment();
		Table_Utils.DeleteCellValue(driver, By.xpath("//span[normalize-space()='Yes']"), 2);
		Validation_GettingUtils.ValidationMessage(driver);
	}
	
	
	@Test
	public void DT_004()//defect in the system
	{
		loginmethod_user();
		Department dm = new Department(driver);
		dm.ClickDepartment();
		Table_Utils.EditCellValue(driver, 2);
		dm.FillOREdit_Department("bank","department");
		dm.Click_Submit();
		Validation_GettingUtils.ValidationMessage(driver);
	}
}
