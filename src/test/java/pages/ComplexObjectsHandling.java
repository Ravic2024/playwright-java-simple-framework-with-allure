package pages;

import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import io.qameta.allure.Step;
import utils.ConfigReader;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ComplexObjectsHandling {

    private final Page page;
    private final Locator iFrameDemoLink;
    private final Locator iFrameLocator;
    private final Locator nestedFrameLink;
    private final FrameLocator topFrame;
    private final FrameLocator bottomFrame;
    private final FrameLocator middleFrame;
    private final FrameLocator leftFrame;
    private final FrameLocator rightFrame;

    public ComplexObjectsHandling(Page page) {
        this.page = page;
        this.iFrameLocator = page.frameLocator("#iFrame1").
                locator("//div[@class='rsw-ce']");
        this.iFrameDemoLink = page.getByRole(
                AriaRole.LINK,
                new Page.GetByRoleOptions().setName("iFrame Demo")
        );
        this.nestedFrameLink = page.getByRole(
                AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Nested Frames")
        );

        this.topFrame = page.frameLocator("[name='frame-top']");
        this.bottomFrame = page.frameLocator("[name='frame-bottom']");
        this.leftFrame   = bottomFrame.frameLocator("[name='frame-left']");
        this.middleFrame = bottomFrame.frameLocator("[name='frame-middle']");
        this.rightFrame  = bottomFrame.frameLocator("[name='frame-right']");
    }

    @Step("Open application URL: {url}")
    public void open(String app) {
        page.navigate(ConfigReader.get(app));
    }

    @Step("Verify 'iFrame Demo' link is visible on page")
    public boolean isiFrameDemoVisible() {
        iFrameDemoLink.waitFor();
        return iFrameDemoLink.isVisible();
    }

    @Step("Click on 'iFrame Demo' link")
    public void clickiFrameDemo() {
        iFrameDemoLink.waitFor();
        iFrameDemoLink.click();
    }

    @Step("Enter message inside iFrame")
    public void enterMessageInsideIframe(String message) throws InterruptedException {
        page.waitForLoadState(LoadState.LOAD);
        iFrameLocator.waitFor();
        Thread.sleep(1000);
        assertThat(iFrameLocator).isVisible();
        iFrameLocator.click();
        iFrameLocator.clear();
        iFrameLocator.pressSequentially(message);
    }

    public Locator getIframeLocator() {
        return iFrameLocator;
    }

    public void browserBack() {
        page.goBack();
        page.waitForLoadState(LoadState.LOAD);
    }

    @Step("Verify 'Nested Frame' link is visible on page")
    public boolean isNestedFrameVisible() {
        nestedFrameLink.waitFor();
        return nestedFrameLink.isVisible();
    }

    @Step("Click on 'Nested Frame' link")
    public void clickNestedFrame() {
        nestedFrameLink.waitFor();
        nestedFrameLink.click();
    }

    @Step("Get TOP text")
    public Locator getTopFrameLocator() {
        return topFrame.locator("p");
    }

    @Step("Get LEFT text")
    public Locator getLeftFrameLocator() {
        return leftFrame.locator("p");
    }


    @Step("Get MIDDLE text")
    public Locator getMiddleFrameLocator() {
        //assertThat(middleFrame.locator("p")).isVisible();
        return middleFrame.locator("p");

    }

    @Step("Get RIGHT text")
    public Locator getRightFrameLocator() {
        return rightFrame.locator("p");

    }


    @Step("Verify TOP frame text is: {expectedText}")
    public void verifyTopFrameText(String expectedText) {
        assertThat(getTopFrameLocator()).hasText(expectedText);
    }

    @Step("Verify LEFT frame text is: {expectedText}")
    public void verifyLeftFrameText(String expectedText) {
        assertThat(getLeftFrameLocator()).hasText(expectedText);
    }

    @Step("Verify MIDDLE frame text is: {expectedText}")
    public void verifyMiddleFrameText(String expectedText) {
        assertThat(getMiddleFrameLocator()).hasText(expectedText);
    }

    @Step("Verify RIGHT frame text is: {expectedText}")
    public void verifyRightFrameText(String expectedText) {
        assertThat(getRightFrameLocator()).hasText(expectedText);
    }


}
