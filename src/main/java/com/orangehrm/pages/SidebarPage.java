package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

/** The left-hand main menu, visible after login. */
public class SidebarPage extends BasePage {

    private static final By ADMIN_MENU = menuItem("Admin");
    private static final By PIM_MENU = menuItem("PIM");

    @Step("Click 'Admin' in the sidebar menu")
    public AdminPage openAdmin() {
        click(ADMIN_MENU);
        return new AdminPage();
    }

    @Step("Click 'PIM' in the sidebar menu")
    public PimPage openPim() {
        click(PIM_MENU);
        return new PimPage();
    }

    @Step("Check that '{0}' is displayed in the sidebar menu")
    public boolean isMenuItemDisplayed(String name) {
        try {
            return waitForVisible(menuItem(name)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    private static By menuItem(String name) {
        return By.xpath("//span[normalize-space()='" + name + "']");
    }
}
