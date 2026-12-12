package com.orangehrm.tests;

import com.orangehrm.dataproviders.LoginDataProvider;
import com.orangehrm.models.LoginData;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

@Epic("OrangeHRM")
@Feature("Login")
public class LoginTest extends BaseTest {

    @Test(description = "TC1 - Login with valid credentials",
            dataProvider = "validLogin", dataProviderClass = LoginDataProvider.class)
    @Description("Valid credentials open the dashboard")
    public void loginWithValidCredentials(LoginData data) {
        LoginPage loginPage = new LoginPage();
        loginPage.login(data.username(), data.password());

        DashboardPage dashboardPage = new DashboardPage().waitUntilLoaded();

        Assert.assertTrue(dashboardPage.getCurrentUrl().contains("/dashboard/index"),
                "URL should contain /dashboard/index but was: " + dashboardPage.getCurrentUrl());
        Assert.assertTrue(dashboardPage.isHeaderDisplayed(), "The Dashboard header is not displayed");
        Assert.assertEquals(dashboardPage.getHeaderText(), "Dashboard", "Dashboard header text is wrong");
    }

    @Test(description = "TC2 - Login with invalid credentials",
            dataProvider = "invalidLogins", dataProviderClass = LoginDataProvider.class)
    @Description("Invalid credentials show the 'Invalid credentials' alert")
    public void loginWithInvalidCredentials(LoginData data) {
        LoginPage loginPage = new LoginPage();
        loginPage.login(data.username(), data.password());

        Assert.assertEquals(loginPage.getAlertMessage(), "Invalid credentials",
                "Wrong alert message for case: " + data.description());
    }

    @Test(description = "TC3 - Login with empty fields")
    @Description("Empty username and password show 'Required' under both fields")
    public void loginWithEmptyFields() {
        LoginPage loginPage = new LoginPage();
        loginPage.login("", "");

        List<String> messages = loginPage.getFieldErrorMessages();

        Assert.assertEquals(messages.size(), 2, "Expected a validation message under each field");
        Assert.assertEquals(messages.get(0), "Required", "Username validation message is wrong");
        Assert.assertEquals(messages.get(1), "Required", "Password validation message is wrong");
    }
}
