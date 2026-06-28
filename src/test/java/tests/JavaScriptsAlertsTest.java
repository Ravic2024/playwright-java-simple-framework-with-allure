package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.JavaScriptsAlerts;

public class JavaScriptsAlertsTest extends BaseTest {

    @Test(description = "Verify JavaScripts Alerts works successfully")
    @Story("Open login page")
    @Description("Verify playwright works for JavaScript Alerts successfully")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Ravichandran")
    public void verifyComplexObjects() throws InterruptedException {

        JavaScriptsAlerts javaScriptsAlerts = new JavaScriptsAlerts(page);

        javaScriptsAlerts.open("base1.url");
        Assert.assertTrue(javaScriptsAlerts.isJavaScriptAlertsLinkVisible(), "JavaScript Alerts displayed");
        javaScriptsAlerts.clickJavaScriptAlerts();
        javaScriptsAlerts.verifyJsAlertMessageAndAccept("I am an alert box!");
        javaScriptsAlerts.verifyConfirmAlertAndAccept("Press a button!");
        javaScriptsAlerts.verifyPromptAlertAndEnterText("Please enter your name","LamdaTest");


    }



}
