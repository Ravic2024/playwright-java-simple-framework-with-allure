package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import utils.ConfigReader;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class JavaScriptsAlerts {

    private final Page page;
    private final Locator javaScriptAlertsLink;
    private final Locator alertButton;
    private final Locator confirmButton;
    private final Locator promptButton;

    public JavaScriptsAlerts(Page page) {
        this.page = page;

        this.javaScriptAlertsLink = page.getByRole(
                AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Javascript Alerts")
        );

        Locator clickMeButtons = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Click Me")
        );

        this.alertButton = clickMeButtons.nth(0);
        this.confirmButton = clickMeButtons.nth(1);
        this.promptButton = clickMeButtons.nth(2);
    }

    @Step("Open application URL: {app}")
    public void open(String app) {
        page.navigate(ConfigReader.get(app));
    }

    @Step("Verify 'JavaScript Alerts' link is visible on page")
    public boolean isJavaScriptAlertsLinkVisible() {
        javaScriptAlertsLink.waitFor();
        return javaScriptAlertsLink.isVisible();
    }

    @Step("Click on 'JavaScript Alerts' link")
    public void clickJavaScriptAlerts() {
        javaScriptAlertsLink.waitFor();
        javaScriptAlertsLink.click();
    }

    @Step("Verify JavaScript alert message and accept")
    public void verifyJsAlertMessageAndAccept(String expectedMessage) {

        AtomicBoolean dialogFired = new AtomicBoolean(false);
        AtomicReference<String> actualType = new AtomicReference<>();
        AtomicReference<String> actualMessage = new AtomicReference<>();

        page.onceDialog(dialog -> {
            dialogFired.set(true);
            actualType.set(dialog.type());
            actualMessage.set(dialog.message());

            dialog.accept();
        });
        alertButton.waitFor();
        alertButton.click();

        System.out.println("Dialog fired: " + dialogFired.get());
        System.out.println("Alert Type: " + actualType.get());
        System.out.println("Alert Message: " + actualMessage.get());

        assertTrue(dialogFired.get(), "Alert dialog was not triggered");
        assertEquals(actualType.get(), "alert");
        assertEquals(actualMessage.get(), expectedMessage);
    }

    @Step("Verify confirm alert message and accept")
    public void verifyConfirmAlertAndAccept(String expectedMessage) {

        AtomicBoolean dialogFired = new AtomicBoolean(false);
        AtomicReference<String> actualType = new AtomicReference<>();
        AtomicReference<String> actualMessage = new AtomicReference<>();

        page.onceDialog(dialog -> {
            dialogFired.set(true);
            actualType.set(dialog.type());
            actualMessage.set(dialog.message());

            dialog.accept();
        });
        confirmButton.waitFor();
        confirmButton.click();

        System.out.println("Dialog fired: " + dialogFired.get());
        System.out.println("Confirm Alert Type: " + actualType.get());
        System.out.println("Confirm Alert Message: " + actualMessage.get());

        assertTrue(dialogFired.get(), "Confirm dialog was not triggered");
        assertEquals(actualType.get(), "confirm");
        assertEquals(actualMessage.get(), expectedMessage);
    }

    @Step("Verify prompt alert message and enter text")
    public void verifyPromptAlertAndEnterText(String expectedMessage, String inputText) {

        AtomicBoolean dialogFired = new AtomicBoolean(false);
        AtomicReference<String> actualType = new AtomicReference<>();
        AtomicReference<String> actualMessage = new AtomicReference<>();

        page.onceDialog(dialog -> {
            dialogFired.set(true);
            actualType.set(dialog.type());
            actualMessage.set(dialog.message());

            dialog.accept(inputText);
        });
        promptButton.waitFor();
        promptButton.click();

        System.out.println("Dialog fired: " + dialogFired.get());
        System.out.println("Prompt Alert Type: " + actualType.get());
        System.out.println("Prompt Alert Message: " + actualMessage.get());

        assertTrue(dialogFired.get(), "Prompt dialog was not triggered");
        assertEquals(actualType.get(), "prompt");
        assertEquals(actualMessage.get(), expectedMessage);
    }
}