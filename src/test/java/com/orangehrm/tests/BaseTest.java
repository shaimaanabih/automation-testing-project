package com.orangehrm.tests;

import com.orangehrm.config.ConfigReader;
import com.orangehrm.driver.DriverManager;
import com.orangehrm.models.LoginData;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.JsonDataReader;
import io.qameta.allure.Step;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Every test class extends this. Each test method gets its own browser,
 * opened on the login page, and closed afterwards.
 */
public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverManager.initDriver();
        DriverManager.getDriver().get(ConfigReader.getLoginUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }

    /** Logs in with the valid user from testData.json and waits for the dashboard. */
    @Step("Log in as the valid admin user")
    protected void loginAsAdmin() {
        LoginData admin = JsonDataReader.getValidLogin();
        new LoginPage().login(admin.username(), admin.password());
        new DashboardPage().waitUntilLoaded();
    }
}
