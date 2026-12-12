package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddUserPage extends BasePage {

    @Step("Wait until the Add User page is open")
    public AddUserPage waitUntilOpened() {
        wait.until(ExpectedConditions.urlContains("/admin/saveSystemUser"));
        return this;
    }

    @Step("Check that the 'User Role' field is displayed")
    public boolean isUserRoleDisplayed() {
        return isLabelDisplayed("User Role");
    }

    @Step("Check that the 'Employee Name' field is displayed")
    public boolean isEmployeeNameDisplayed() {
        return isLabelDisplayed("Employee Name");
    }

    @Step("Check that the 'Username' field is displayed")
    public boolean isUsernameDisplayed() {
        return isLabelDisplayed("Username");
    }

    @Step("Check that the 'Password' field is displayed")
    public boolean isPasswordDisplayed() {
        return isLabelDisplayed("Password");
    }

    private boolean isLabelDisplayed(String label) {
        try {
            return waitForVisible(By.xpath("//label[normalize-space()='" + label + "']")).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}
