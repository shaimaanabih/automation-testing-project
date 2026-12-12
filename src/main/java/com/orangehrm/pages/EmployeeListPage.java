package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class EmployeeListPage extends BasePage {

    private static final By EMPLOYEE_NAME_INPUT =
            By.xpath("//label[normalize-space()='Employee Name']/following::input[1]");
    private static final By SEARCH_BUTTON = By.cssSelector("button[type='submit']");
    private static final By RESULT_ROWS = By.cssSelector("div.oxd-table-body div.oxd-table-row");
    private static final By NO_RECORDS_MESSAGE = By.xpath("//span[normalize-space()='No Records Found']");

    @Step("Wait until the Employee List page is open")
    public EmployeeListPage waitUntilOpened() {
        wait.until(ExpectedConditions.urlContains("/pim/viewEmployeeList"));
        return this;
    }

    @Step("Search for employee '{0}'")
    public void searchByName(String employeeName) {
        type(EMPLOYEE_NAME_INPUT, employeeName);
        click(SEARCH_BUTTON);
    }

    @Step("Check that the results table contains '{0}'")
    public boolean isEmployeeListed(String employeeName) {
        String expected = normalize(employeeName);
        try {
            wait.until(d -> rowTexts().stream().anyMatch(text -> text.contains(expected)));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Check that the 'No Records Found' message is displayed")
    public boolean isNoRecordsFoundDisplayed() {
        try {
            return waitForVisible(NO_RECORDS_MESSAGE).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    private List<String> rowTexts() {
        try {
            return driver.findElements(RESULT_ROWS).stream()
                    .map(row -> normalize(row.getText()))
                    .toList();
        } catch (StaleElementReferenceException e) {
            // the table was re-rendered while reading it; the wait will simply try again
            return List.of();
        }
    }

    private static String normalize(String text) {
        return text.replaceAll("\\s+", " ").trim();
    }
}
