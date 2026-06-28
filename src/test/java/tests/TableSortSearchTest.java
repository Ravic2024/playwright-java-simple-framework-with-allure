package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TableSortSearchPage;

import java.util.List;

public class TableSortSearchTest extends BaseTest {

    @Test(description = "Verify Table Sort Search works successfully")
    @Story("Open login page")
    @Description("Verify playwright works for Web Table successfully")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Ravichandran")
    public void verifyBasicWebTableOperations() throws InterruptedException {

        TableSortSearchPage tableSortSearchPage = new TableSortSearchPage(page);

        tableSortSearchPage.open("base1.url");
        Assert.assertTrue(tableSortSearchPage.isTableSortSearLinkVisible(), "Table Sort Search link displayed");
        tableSortSearchPage.clickTableSortSearchLink();
        Assert.assertTrue(tableSortSearchPage.verifyTableIsVisible(),"Table displayed");

        List<String> headers = tableSortSearchPage.getTableHeaders();
        System.out.println("Table Headers: " + headers);
        Allure.step("Table Headers: " + headers);

        int rowCount = tableSortSearchPage.getTotalRowCount();
        System.out.println("Total Rows Displayed: " + rowCount);
        Allure.step("Total Rows Displayed: " + rowCount);

        int columnCount = tableSortSearchPage.getTotalColumnCount();
        System.out.println("Total Columns: " + columnCount);
        Allure.step("Total Columns: " + columnCount);

        String cellValue = tableSortSearchPage.getCellValue(1, 1);
        System.out.println("Cell Value at Row 1 Column 1: " + cellValue);
        Allure.step("Cell Value at Row 1 Column 1: " + cellValue);

        Allure.addAttachment(
                "WebTable Summary",
                "Table Headers: " + headers + "\n" +
                        "Total Rows Displayed: " + rowCount + "\n" +
                        "Total Columns: " + columnCount + "\n" +
                        "Cell Value at Row 1 Column 1: " + cellValue
        );
    }
}
