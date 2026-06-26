package listeners;

import base.BaseTest;
import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

public class AllureTestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        Page page = BaseTest.getCurrentPage();

        if (page == null) {
            return;
        }

        try {
            byte[] screenshot = page.screenshot(
                    new Page.ScreenshotOptions().setFullPage(true));

            Allure.addAttachment(
                    "Failure Screenshot",
                    "image/png",
                    new ByteArrayInputStream(screenshot),
                    ".png");

            Allure.addAttachment(
                    "Current URL",
                    "text/plain",
                    page.url());

            Allure.addAttachment(
                    "Page Title",
                    "text/plain",
                    page.title());
        } catch (RuntimeException exception) {
            Allure.addAttachment(
                    "Screenshot Capture Error",
                    "text/plain",
                    exception.getMessage() == null
                            ? exception.toString()
                            : exception.getMessage());
        }
    }
}
