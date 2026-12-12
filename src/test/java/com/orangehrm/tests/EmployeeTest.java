package com.orangehrm.tests;

import com.orangehrm.dataproviders.EmployeeDataProvider;
import com.orangehrm.models.EmployeeData;
import com.orangehrm.pages.AddEmployeePage;
import com.orangehrm.pages.EmployeeListPage;
import com.orangehrm.pages.PersonalDetailsPage;
import com.orangehrm.pages.PimPage;
import com.orangehrm.pages.SidebarPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("PIM")
public class EmployeeTest extends BaseTest {

    @Test(description = "TC4 - Search for an existing employee",
            dataProvider = "existingEmployee", dataProviderClass = EmployeeDataProvider.class)
    @Description("Searching a known employee name shows that employee in the results table")
    public void searchForExistingEmployee(EmployeeData employee) {
        loginAsAdmin();
        PimPage pim = new SidebarPage().openPim();
        EmployeeListPage employeeList = pim.openEmployeeList();

        employeeList.searchByName(employee.fullName());

        Assert.assertTrue(employeeList.isEmployeeListed(employee.fullName()),
                "The results table does not contain the employee: " + employee.fullName());
    }

    @Test(description = "TC5 - Search for a non-existing employee",
            dataProvider = "nonExistingEmployee", dataProviderClass = EmployeeDataProvider.class)
    @Description("Searching a random name shows 'No Records Found'")
    public void searchForNonExistingEmployee(EmployeeData employee) {
        loginAsAdmin();
        PimPage pim = new SidebarPage().openPim();
        EmployeeListPage employeeList = pim.openEmployeeList();

        employeeList.searchByName(employee.fullName());

        Assert.assertTrue(employeeList.isNoRecordsFoundDisplayed(),
                "'No Records Found' is not displayed for: " + employee.fullName());
    }

    @Test(description = "TC6 - Open the Add Employee page")
    @Description("The Add Employee page opens from the PIM menu and shows First Name and Last Name")
    public void openAddEmployeePage() {
        loginAsAdmin();
        PimPage pim = new SidebarPage().openPim();
        AddEmployeePage addEmployee = pim.openAddEmployee();

        Assert.assertTrue(addEmployee.getCurrentUrl().contains("/pim/addEmployee"),
                "URL should contain /pim/addEmployee but was: " + addEmployee.getCurrentUrl());
        Assert.assertTrue(addEmployee.isFirstNameDisplayed(), "The 'First Name' field is not displayed");
        Assert.assertTrue(addEmployee.isLastNameDisplayed(), "The 'Last Name' field is not displayed");
    }

    @Test(description = "TC7 - Add an employee with an empty required field",
            dataProvider = "lastNameOnlyEmployee", dataProviderClass = EmployeeDataProvider.class)
    @Description("Saving with only the Last Name shows 'Required' under First Name")
    public void addEmployeeWithEmptyFirstName(EmployeeData employee) {
        loginAsAdmin();
        PimPage pim = new SidebarPage().openPim();
        AddEmployeePage addEmployee = pim.openAddEmployee();

        addEmployee.enterLastName(employee.lastName());
        addEmployee.clickSave();

        Assert.assertEquals(addEmployee.getFirstNameError(), "Required",
                "Wrong validation message under 'First Name'");
    }

    @Test(description = "TC8 - End-to-end: add a new employee successfully",
            dataProvider = "newEmployee", dataProviderClass = EmployeeDataProvider.class)
    @Description("A saved employee opens on Personal Details and can then be found in the Employee List")
    public void addNewEmployeeEndToEnd(EmployeeData employee) {
        String fullName = employee.firstName() + " " + employee.lastName();

        loginAsAdmin();
        PimPage pim = new SidebarPage().openPim();
        AddEmployeePage addEmployee = pim.openAddEmployee();
        addEmployee.enterFirstName(employee.firstName());
        addEmployee.enterLastName(employee.lastName());
        addEmployee.clickSave();

        PersonalDetailsPage personalDetails = new PersonalDetailsPage().waitUntilOpened();
        Assert.assertTrue(personalDetails.getCurrentUrl().contains("/pim/viewPersonalDetails"),
                "URL should contain /pim/viewPersonalDetails but was: " + personalDetails.getCurrentUrl());
        Assert.assertTrue(personalDetails.isHeaderDisplayed(), "The 'Personal Details' header is not displayed");

        EmployeeListPage employeeList = new SidebarPage().openPim().openEmployeeList();
        employeeList.searchByName(fullName);

        Assert.assertTrue(employeeList.isEmployeeListed(fullName),
                "The new employee was not found in the results: " + fullName);
    }
}
