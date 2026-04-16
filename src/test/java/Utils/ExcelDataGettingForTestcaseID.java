package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataGettingForTestcaseID {

	private static Map<String, List<String>> excelData = new HashMap<>();

	// Load Excel without headers
	public static void loadExcel(String sheetName) throws IOException {
		String filePath = System.getProperty("user.dir") + "/Test_Data/TestData_SingleData.xlsx";
		excelData.clear();
		FileInputStream fis = new FileInputStream(filePath);
		Workbook workbook = new XSSFWorkbook(fis);
		Sheet sheet = workbook.getSheet(sheetName);

		int rowCount = sheet.getPhysicalNumberOfRows();

		for (int i = 0; i < rowCount; i++) {
			Row row = sheet.getRow(i);
			if (row == null)
				continue;

			String testCaseId = getCellValueAsString(row.getCell(0));
			if (testCaseId == null || testCaseId.trim().isEmpty())
				continue;

			List<String> rowData = new ArrayList<>();
			for (int j = 1; j < row.getPhysicalNumberOfCells(); j++) {
				rowData.add(getCellValueAsString(row.getCell(j)));
			}
			excelData.put(testCaseId, rowData);
		}
		workbook.close();
	}

	// Get all data for a given test case ID as a List
	public static List<String> getRowData(String testCaseId) {
		return excelData.getOrDefault(testCaseId, new ArrayList<>());
	}

	// Get specific data by index
	public static String getData(String testCaseId, int index) {
		List<String> row = excelData.get(testCaseId);
		if (row != null && index >= 0 && index < row.size()) {
			return row.get(index);
		}
		return "";
	}

	private static String getCellValueAsString(Cell cell) {
		if (cell == null)
			return "";
		switch (cell.getCellType()) {
		case STRING:
			return cell.getStringCellValue();
		case NUMERIC:
			return String.valueOf((int) cell.getNumericCellValue());
		case BOOLEAN:
			return String.valueOf(cell.getBooleanCellValue());
		case FORMULA:
			return cell.getCellFormula();
		default:
			return "";
		}
	}

}
