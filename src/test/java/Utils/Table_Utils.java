package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Table_Utils {

	
	
	public static String getCellValue(WebDriver driver, By tableLocator, int rowIndex, int colIndex) {
        WebElement table = driver.findElement(tableLocator);

        // XPath to find the specific cell inside the given table
        String cellXpath = ".//tr[" + rowIndex + "]//td[" + colIndex + "]";
        WebElement cell = table.findElement(By.xpath(cellXpath));

        return cell.getText().trim();
    }
	
	public static void DeleteCellValue(WebDriver driver, By Yes_bn,int rowIndex)
	{
		String cellXpath = "//tr[" + rowIndex + "]";
        WebElement cell = driver.findElement(By.xpath(cellXpath));
        try {
            WebElement deleteButton = cell.findElement(By.xpath(".//button[contains(@class,'ant-btn css-dev-only-do-not-override-mc1tut ant-btn-default ant-btn-dangerous ant-btn-color-dangerous ant-btn-variant-outlined ant-btn-sm ant-btn-icon-only')]"));
            deleteButton.click();
            driver.findElement(Yes_bn).click();
            System.out.println("Delete action performed on row " + rowIndex );
        } catch (Exception e) {
            System.out.println("No delete button found in the specified cell.");
        }

	}
	
	public static void EditCellValue(WebDriver driver, int rowIndex)
	{
		String cellXpath = "//tr[" + rowIndex + "]";
        WebElement cell = driver.findElement(By.xpath(cellXpath));
        try {
            WebElement EditButton = cell.findElement(By.xpath(".//span[@class=\"anticon anticon-edit\"]"));
            EditButton.click();
            System.out.println("Edit action performed on row " + rowIndex );
        } catch (Exception e) {
            System.out.println("No edit button found in the specified cell.");
        }

	}
	
}
