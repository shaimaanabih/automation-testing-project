package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DashboardPage extends BasePage {

    private static final String DASHBOARD_URL_PART = "/dashboard/index";
    private static final By HEADER = By.xpath("//h6[normalize-space()='Dashboard']");

    @Step("Wait until the dashboard page is open")
    public DashboardPage waitUntilLoaded() {
        wait.until(ExpectedConditions.urlContains(DASHBOARD_URL_PART));
        return this;
    }

    @Step("Check that the 'Dashboard' header is displayed")
    public boolean isHeaderDisplayed() {
        return waitForVisible(HEADER).isDisplayed();
    }

    @Step("Read the dashboard header text")
    public String getHeaderText() {
        return getText(HEADER);
    }
}
