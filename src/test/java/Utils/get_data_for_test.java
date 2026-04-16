package Utils;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class get_data_for_test {

	
	
	@DataProvider(name="login data 1")
	public Object[][] getlogindata1()
	{
		return new Object[][] {
			{"user1","pass1"},
			{"user2","pass2"}
		};
	}
	
	public Object[][] provideExcelData() throws IOException {
	    String path = System.getProperty("user.dir") + "/Test_Data/TestData.xlsx";
	    return ExcelUtils2D.getSheetData(path, "Sheet1");
	}
//	//in testng giving data
//	@Parameters({"",""})
//	
//	{
//		
//	}
//	
	
	
}
