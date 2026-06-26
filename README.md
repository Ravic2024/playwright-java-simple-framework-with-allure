# Playwright Java Simple Framework with Allure

Beginner-friendly framework using:

- OpenJDK 21
- Maven
- Playwright Java
- TestNG
- Page Object Model
- Allure Report
- Automatic failure screenshot

## Allure results location

Every test execution writes Allure JSON files and attachments to:

```text
target/allure-results
```

`mvn clean test` deletes the previous `target` folder and produces fresh results.

## Run tests

```bash
mvn clean test
```

## Open Allure report directly

```bash
mvn allure:serve
```

This creates and opens a temporary Allure report using the files from
`target/allure-results`.

## Generate a permanent HTML report

```bash
mvn allure:report
```

The generated HTML report is stored under:

```text
target/allure-report
```

## Record actions such as click, fill and dropdown selection

Add `@Step` to Page Object methods:

```java
@Step("Click the Submit button")
public void clickSubmit() {
    submitButton.click();
}

@Step("Select country: {country}")
public void selectCountry(String country) {
    countryDropdown.selectOption(
        new SelectOption().setLabel(country)
    );
}
```

Allure will display these methods as individual test steps.

## Failure evidence

When a test fails, the framework automatically adds:

- Full-page screenshot
- Current URL
- Page title

to the failed test in Allure.
