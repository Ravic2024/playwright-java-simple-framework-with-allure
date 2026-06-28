package tests;

import base.BaseTest;
import com.microsoft.playwright.Page;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ComplexObjectsHandling;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ComplexObjectsHandlingTest extends BaseTest {

    @Test(description = "Verify Complex objects works successfully")
    @Story("Open login page")
    @Description("Verify playwright works for complex Web Elements successfully")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Ravichandran")
    public void verifyComplexObjects() throws InterruptedException {

        ComplexObjectsHandling complexObjectsHandling = new ComplexObjectsHandling(page);

        complexObjectsHandling.open("base1.url");
        Assert.assertTrue(complexObjectsHandling.isiFrameDemoVisible(), "iFrame demo link displayed");
        complexObjectsHandling.clickiFrameDemo();
        complexObjectsHandling.enterMessageInsideIframe("iFrame verified in Playwright");
        assertThat(complexObjectsHandling.getIframeLocator()).hasText("iFrame verified in Playwright");
        complexObjectsHandling.browserBack();
        Assert.assertTrue(complexObjectsHandling.isNestedFrameVisible(), "Nested Frames link displayed");
        complexObjectsHandling.clickNestedFrame();
        complexObjectsHandling.verifyTopFrameText("Top");
        complexObjectsHandling.verifyLeftFrameText("Left");
        complexObjectsHandling.verifyMiddleFrameText("Middle");
        complexObjectsHandling.verifyRightFrameText("Right");


    }










}
