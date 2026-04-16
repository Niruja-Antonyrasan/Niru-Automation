package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataHelper {

    private static Map<String, Map<String, String>> excelData = new HashMap<>();

    public static void loadExcel(String sheetName) throws IOException {
    	String filePath=System.getProperty("user.dir") + "/Test_Data/TestData_SingleData.xlsx";
        excelData.clear();
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet(sheetName);

        Row headerRow = sheet.getRow(0);
        int colCount = headerRow.getPhysicalNumberOfCells();
        int rowCount = sheet.getPhysicalNumberOfRows();

        for (int i = 1; i < rowCount; i++) {
            Row row = sheet.getRow(i);
            if (row == null) continue;
            String testCaseId = getCellValueAsString(row.getCell(0));
            if (testCaseId == null || testCaseId.trim().isEmpty()) continue;
            Map<String, String> rowData = new HashMap<>();

            for (int j = 1; j < colCount; j++) {
                String columnName = getCellValueAsString(headerRow.getCell(j));
                String cellValue = getCellValueAsString(row.getCell(j));
                rowData.put(columnName, cellValue);
            }
            excelData.put(testCaseId, rowData);
        }
        workbook.close();
    }

    public static String getField(String testCaseId, String columnName) {
        Map<String, String> row = excelData.get(testCaseId);
        if (row != null) {
            return row.getOrDefault(columnName, "");
        }
        return "";
    }

    private static String getCellValueAsString(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue();
            case NUMERIC: return String.valueOf((int) cell.getNumericCellValue());
            case BOOLEAN: return String.valueOf(cell.getBooleanCellValue());
            case FORMULA: return cell.getCellFormula();
            default: return "";
        }
    }
}
