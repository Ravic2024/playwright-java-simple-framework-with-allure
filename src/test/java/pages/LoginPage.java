package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

public class LoginPage {

    private final Page page;
    private final Locator loginButton;

    public LoginPage(Page page) {
        this.page = page;
        this.loginButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Login"));
    }

    @Step("Open application URL: {url}")
    public void open(String url) {
        page.navigate(url);
    }

    @Step("Verify that the Login button is visible")
    public boolean isLoginButtonVisible() {
        return loginButton.isVisible();
    }

    @Step("Read the page title")
    public String getPageTitle() {
        return page.title();
    }

    /*
     * Add @Step to future page actions so Allure clearly shows:
     * - which button was clicked
     * - which value was entered
     * - which dropdown option was selected
     *
     * Example:
     *
     * @Step("Select country: {country}")
     * public void selectCountry(String country) {
     *     countryDropdown.selectOption(new SelectOption().setLabel(country));
     * }
     */
}
