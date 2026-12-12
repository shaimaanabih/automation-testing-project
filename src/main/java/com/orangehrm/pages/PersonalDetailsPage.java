package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** The page OrangeHRM opens after an employee is saved. */
public class PersonalDetailsPage extends BasePage {

    private static final By HEADER = By.xpath("//h6[normalize-space()='Personal Details']");

    @Step("Wait until the Personal Details page is open")
    public PersonalDetailsPage waitUntilOpened() {
        wait.until(ExpectedConditions.urlContains("/pim/viewPersonalDetails"));
        return this;
    }

    @Step("Check that the 'Personal Details' header is displayed")
    public boolean isHeaderDisplayed() {
        return waitForVisible(HEADER).isDisplayed();
    }
}
