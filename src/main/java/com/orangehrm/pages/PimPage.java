package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

/** The top tabs inside the PIM module. */
public class PimPage extends BasePage {

    private static final By EMPLOYEE_LIST_TAB = By.xpath("//a[normalize-space()='Employee List']");
    private static final By ADD_EMPLOYEE_TAB = By.xpath("//a[normalize-space()='Add Employee']");

    @Step("Click the 'Employee List' tab")
    public EmployeeListPage openEmployeeList() {
        click(EMPLOYEE_LIST_TAB);
        return new EmployeeListPage().waitUntilOpened();
    }

    @Step("Click the 'Add Employee' tab")
    public AddEmployeePage openAddEmployee() {
        click(ADD_EMPLOYEE_TAB);
        return new AddEmployeePage().waitUntilOpened();
    }
}
