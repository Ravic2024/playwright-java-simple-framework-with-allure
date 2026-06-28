package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SimpleBuiltInLocators;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SimpleBuiltInLocatorTest extends BaseTest {

    @Test(description = "Verify Simple BuiltIn Locators works for Web Elements successfully")
    @Story("Open login page")
    @Description("Verify Simple BuiltIn Locators works for Web Elements successfully")
    @Severity(SeverityLevel.CRITICAL)
    @Owner("Ravichandran")
    public void verifySimpleBuiltInLocators() throws InterruptedException {
        SimpleBuiltInLocators simpleBuiltInLocators = new SimpleBuiltInLocators(page);
        simpleBuiltInLocators.open("base1.url");
        Assert.assertTrue(simpleBuiltInLocators.isSimpleFormDemoVisible(), "Simple Form Demo displayed");
        simpleBuiltInLocators.clickSimpleFormDemo();
        simpleBuiltInLocators.enterValues(10,15);
        simpleBuiltInLocators.clickGemSum();
        //assertThat(simpleBuiltInLocators.getMessageLocator()).hasText("25");
        simpleBuiltInLocators.verifyLogoVisible();
        simpleBuiltInLocators.verifyLogoSrc();
        simpleBuiltInLocators.browserBack();
        Assert.assertTrue(simpleBuiltInLocators.isCheckboxDemoVisible(), "Check box demo displayed");
        simpleBuiltInLocators.clickCheckboxDemo();

        Allure.step("Verify checkbox is NOT checked", () -> {
            assertThat(simpleBuiltInLocators.getCheckBoxLocator()).not().isChecked();
        });
        simpleBuiltInLocators.clickCheckbox();
        Allure.step("Verify checkbox is checked", () -> {
            assertThat(simpleBuiltInLocators.getCheckBoxLocator()).isChecked();
        });
        simpleBuiltInLocators.clickCheckbox();
        Allure.step("Verify checkbox is NOT checked", () -> {
            assertThat(simpleBuiltInLocators.getCheckBoxLocator()).not().isChecked();
        });
        simpleBuiltInLocators.browserBack();
        Assert.assertTrue(simpleBuiltInLocators.isDropDownLinkVisible(), "Drop down list demo displayed");
        simpleBuiltInLocators.clickDDownListLink();
        simpleBuiltInLocators.clickSelectDropDown();
        simpleBuiltInLocators.selectByText("Tuesday");
        simpleBuiltInLocators.clickSelectDropDown();
        simpleBuiltInLocators.selectByIndex(4);
        simpleBuiltInLocators.selectByValue("Saturday");
        simpleBuiltInLocators.selectMultipleByValues();
        simpleBuiltInLocators.selectMultipleBySelectOptionClass();
    }

}
