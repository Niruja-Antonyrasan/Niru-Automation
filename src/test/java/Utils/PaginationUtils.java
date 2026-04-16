package Utils;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaginationUtils {

	public static boolean searchTableWithPagination(WebDriver driver, By tableRowsLocator, By paginationNextBtn, String searchText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        boolean found = false;

        while (true) {
            // 1. Wait for rows to load
            List<WebElement> rows = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(tableRowsLocator));

            // 2. Loop through each row
            for (WebElement row : rows) {
                if (row.getText().contains(searchText)) {
                    System.out.println(searchText + "' in row: " + row.getText());
                    found = true;
                    return true; // stop when found
                }
            }

            // 3. Check if Next button is enabled
            WebElement nextBtn;
            try {
                nextBtn = driver.findElement(paginationNextBtn);
            } catch (NoSuchElementException e) {
                break; // no next button
            }

            if (nextBtn.getAttribute("class").contains("disabled")) {
                break; // reached last page
            }

            // 4. Click Next page
            nextBtn.click();

            // 5. Wait for table to refresh
            wait.until(ExpectedConditions.stalenessOf(rows.get(0)));
        }

        if (!found) {
            System.out.println(searchText + "' not found in any page.");
        }
        return found;
    }
}
