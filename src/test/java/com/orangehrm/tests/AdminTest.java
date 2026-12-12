package com.orangehrm.tests;

import com.orangehrm.pages.AddUserPage;
import com.orangehrm.pages.SidebarPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("Admin")
public class AdminTest extends BaseTest {

    @Test(description = "TC9 - Verify the Admin > Add User page")
    @Description("The Add User form contains User Role, Employee Name, Username and Password")
    public void verifyAddUserPage() {
        loginAsAdmin();
        AddUserPage addUser = new SidebarPage().openAdmin().openUsers().clickAdd();

        Assert.assertTrue(addUser.isUserRoleDisplayed(), "The 'User Role' field is not displayed");
        Assert.assertTrue(addUser.isEmployeeNameDisplayed(), "The 'Employee Name' field is not displayed");
        Assert.assertTrue(addUser.isUsernameDisplayed(), "The 'Username' field is not displayed");
        Assert.assertTrue(addUser.isPasswordDisplayed(), "The 'Password' field is not displayed");
    }
}
