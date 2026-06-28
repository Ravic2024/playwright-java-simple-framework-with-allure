package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.SelectOption;
import io.qameta.allure.Step;
import utils.ConfigReader;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class SimpleBuiltInLocators {

    private final Page page;
    private final Locator simpleFormDemo;
    private final Locator enterFirstInput;
    private final Locator secondInput;
    private final Locator getGetSumButton;
    private final Locator messageText;
    private final Locator appLogo;
    private final Locator checkboxDemoLink;
    private final Locator checkbox;
    private final Locator ddownListLink;
    private final Locator selectDown;
    private final Locator multiSelect;

    public SimpleBuiltInLocators(Page page) {
        this.page = page;
        this.simpleFormDemo = page.getByRole(
                AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Simple Form Demo")
        );
        this.enterFirstInput = page.getByPlaceholder("Please enter first value");
        this.secondInput = page.getByPlaceholder("Please enter second value");
        this.getGetSumButton = page.getByRole(
                AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Get Sum")
        );
        this.messageText = page.locator("#addmessage");
        this.appLogo = page.getByRole(AriaRole.IMG,
                new Page.GetByRoleOptions().setName("Logo"));
        //OR this.appLogo = page.getByAltText('Logo');

        this.checkboxDemoLink = page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Checkbox Demo"));
        this.checkbox = page.getByRole(AriaRole.CHECKBOX,
                new Page.GetByRoleOptions().setName("Click on check box"));

        this.ddownListLink = page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Select Dropdown List"));

        this.selectDown = page.locator("#select-demo");
        this.multiSelect = page.locator("#multi-select");

    }

    @Step("Open application URL: {url}")
    public void open(String app) {
        page.navigate(ConfigReader.get(app));
    }

    @Step("Verify 'Simple Form Demo' link is visible on page")
    public boolean isSimpleFormDemoVisible() {
        simpleFormDemo.waitFor();
        return simpleFormDemo.isVisible();
    }

    @Step("Click on 'Simple Form Demo' link")
    public void clickSimpleFormDemo() {
        simpleFormDemo.waitFor();
        simpleFormDemo.click();
    }

    @Step("Entered the message in the text box")
    public void enterValues(int firstValue, int secondValue) {
        enterFirstInput.click();
        enterFirstInput.fill(String.valueOf(firstValue));
        secondInput.click();
        secondInput.fill(String.valueOf(secondValue));
    }

    @Step("Click the Get Checked Value Button")
    public void clickGemSum() {
        page.getByText("Get Sum").click();
    }

    public Locator getMessageLocator() {
        return messageText;
    }

    @Step("Verify Logo is visible on page")
    public void verifyLogoVisible() {
        assertThat(appLogo).isVisible();
    }

    @Step("Verify Logo source attribute")
    public void verifyLogoSrc() {
        assertThat(appLogo)
                .hasAttribute("src",
                        "https://assets.testmuai.com/resources/images/logos/logo.svg");
    }

    public void browserBack() {
        page.goBack();
        page.waitForLoadState(LoadState.LOAD);
    }


    @Step("Verify 'Checkbox Demo' link is visible")
    public boolean isCheckboxDemoVisible() {
        checkboxDemoLink.waitFor();
        return checkboxDemoLink.isVisible();
    }

    @Step("Click on 'Checkbox Demo' link")
    public void clickCheckboxDemo() {
        checkboxDemoLink.waitFor();
        checkboxDemoLink.click();
    }

    public Locator getCheckBoxLocator() {
        return checkbox;
    }

    @Step("Click on Checkbox")
    public void clickCheckbox() {
        checkbox.waitFor();
        checkbox.click();
    }

    @Step("Verify 'Drop down' link is visible")
    public boolean isDropDownLinkVisible() {
        ddownListLink.waitFor();
        return ddownListLink.isVisible();
    }

    @Step("Click on 'Drop down' link")
    public void clickDDownListLink() {
        ddownListLink.waitFor();
        ddownListLink.click();
    }

    @Step("Clicked the Select Drop down")
    public void clickSelectDropDown() {
        selectDown.click();
    }

    @Step("Select day by visible text: {day}")
    public void selectByText(String day) {
        selectDown.selectOption(day);
    }

    @Step("Select day by index: {i}")
    public void selectByIndex(int i) {
        selectDown.selectOption(new SelectOption().setIndex(i));
    }

    @Step("Select day by value: {day}")
    public void selectByValue(String day) {
        selectDown.selectOption(new SelectOption().setValue(day));
    }

    @Step("Select multiple by values")
    public void selectMultipleByValues() {
        multiSelect.selectOption(
                new String[]{"California", "Texas"}
        );
    }

    @Step("Select multiple by Select option class")
    public void selectMultipleBySelectOptionClass() {
        multiSelect.selectOption(
                new SelectOption[]
                        {
                                new SelectOption().setValue("California"),
                                new SelectOption().setValue("Texas")
                        }
        );

    }



}