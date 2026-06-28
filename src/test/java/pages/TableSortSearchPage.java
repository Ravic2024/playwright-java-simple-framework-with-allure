package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import utils.ConfigReader;

import java.util.ArrayList;
import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class TableSortSearchPage {


    private final Page page;
    private final Locator tableSortSearchLink;
    private final Locator table;
    private final Locator tableHeaders;
    private final Locator tableRows;


    public TableSortSearchPage(Page page) {
        this.page = page;
        this.tableSortSearchLink = page.getByRole(
                AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Table Sort & Search")
        );
        this.table = page.locator("#example");
        this.tableHeaders = table.locator("thead tr th");
        this.tableRows = table.locator("tbody tr");
    }

    @Step("Open application URL: {app}")
    public void open(String app) {
        page.navigate(ConfigReader.get(app));
    }

    public boolean isTableSortSearLinkVisible(){
        tableSortSearchLink.waitFor();
        return tableSortSearchLink.isVisible();
    }

    public void clickTableSortSearchLink(){
        tableSortSearchLink.waitFor();
        tableSortSearchLink.click();
    }

    @Step("Locate and verify table is visible")
    public boolean verifyTableIsVisible() {
        table.waitFor();
        return table.isVisible();
    }


    @Step("Read all table headers")
    public List<String> getTableHeaders() {
        List<String> headers = new ArrayList<>();

        int headerCount = tableHeaders.count();

        for (int i = 0; i < headerCount; i++) {
            headers.add(tableHeaders.nth(i).textContent().trim());
        }

        return headers;
    }


    @Step("Count total rows displayed in table")
    public int getTotalRowCount() {
        return tableRows.count();
    }

    @Step("Count total columns in table")
    public int getTotalColumnCount() {
        return tableHeaders.count();
    }



    @Step("Read cell value from row {rowNumber} and column {columnNumber}")
    public String getCellValue(int rowNumber, int columnNumber) {
        // rowNumber = 1 means first row
        // columnNumber = 1 means first column

        Locator row = tableRows.nth(rowNumber - 1);
        Locator cell = row.locator("td").nth(columnNumber - 1);

        return cell.textContent().trim();
    }

    public Locator getTableLocator() {
        return table;
    }

}
