package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import utils.ConfigReader;

public class LoginPage {

    private final Page page;
    private final Locator headerName;

    public LoginPage(Page page) {
        this.page = page;
        this.headerName = page.getByText("Selenium Playground");
    }

    @Step("Open application URL: {url}")
    public void open(String app) {
        page.navigate(ConfigReader.get(app));
    }


    @Step("Verify that the header name is visible")
    public boolean isHeaderNameVisible() {
        return headerName.isVisible();
    }

    @Step("Read the page title")
    public String getPageTitle() {
        return page.title();
    }
}
