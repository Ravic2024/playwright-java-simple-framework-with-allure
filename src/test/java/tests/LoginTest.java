package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

@Epic("Sample Application Automation")
@Feature("Login")
public class LoginTest extends BaseTest {

    @Test(description = "Verify that the login page opens successfully")
    @Story("Open login page")
    @Description("Opens the Cyclos login page and verifies that the Login button is visible.")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Ravichandran")
    public void verifyLoginPageOpens() {
        LoginPage loginPage = new LoginPage(page);

        loginPage.open(ConfigReader.get("base.url"));

        Assert.assertTrue(
                loginPage.isLoginButtonVisible(),
                "Login button should be visible");

        System.out.println("Page title: " + loginPage.getPageTitle());
    }
}
