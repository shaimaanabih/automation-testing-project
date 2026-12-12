package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddEmployeePage extends BasePage {

    private static final By FIRST_NAME_INPUT = By.cssSelector("input[placeholder='First Name']");
    private static final By LAST_NAME_INPUT = By.cssSelector("input[placeholder='Last Name']");
    private static final By SAVE_BUTTON = By.cssSelector("button[type='submit']");
    private static final By FORM_LOADER = By.cssSelector(".oxd-form-loader");
    private static final By FIRST_NAME_ERROR =
            By.xpath("//input[@placeholder='First Name']/following::span[normalize-space()='Required'][1]");

    @Step("Wait until the Add Employee page is open")
    public AddEmployeePage waitUntilOpened() {
        wait.until(ExpectedConditions.urlContains("/pim/addEmployee"));
        return this;
    }

    @Step("Check that the 'First Name' field is displayed")
    public boolean isFirstNameDisplayed() {
        return waitForVisible(FIRST_NAME_INPUT).isDisplayed();
    }

    @Step("Check that the 'Last Name' field is displayed")
    public boolean isLastNameDisplayed() {
        return waitForVisible(LAST_NAME_INPUT).isDisplayed();
    }

    @Step("Type first name '{0}'")
    public void enterFirstName(String firstName) {
        type(FIRST_NAME_INPUT, firstName);
    }

    @Step("Type last name '{0}'")
    public void enterLastName(String lastName) {
        type(LAST_NAME_INPUT, lastName);
    }

    @Step("Click 'Save'")
    public void clickSave() {
        // the form shows a loading overlay for a moment when the page opens
        wait.until(ExpectedConditions.invisibilityOfElementLocated(FORM_LOADER));
        click(SAVE_BUTTON);
    }

    @Step("Read the validation message under 'First Name'")
    public String getFirstNameError() {
        return getText(FIRST_NAME_ERROR);
    }
}
