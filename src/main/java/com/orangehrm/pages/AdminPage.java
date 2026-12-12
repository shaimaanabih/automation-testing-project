package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;

import java.util.List;

/** The top tabs inside the Admin module. */
public class AdminPage extends BasePage {

    private static final By USER_MANAGEMENT_TAB = By.xpath("//span[normalize-space()='User Management']");
    private static final By USERS_OPTION = By.xpath("//a[normalize-space()='Users']");

    @Step("Open 'User Management' > 'Users'")
    public UsersPage openUsers() {
        // The tab can ignore a click made while the page is still loading,
        // so click it again until the dropdown with 'Users' is really open.
        wait.until(d -> {
            if (isUsersOptionDisplayed()) {
                return true;
            }
            try {
                d.findElement(USER_MANAGEMENT_TAB).click();
            } catch (WebDriverException e) {
                // the page is still loading, the wait will try again
            }
            return false;
        });
        click(USERS_OPTION);
        return new UsersPage();
    }

    private boolean isUsersOptionDisplayed() {
        try {
            List<WebElement> options = driver.findElements(USERS_OPTION);
            return !options.isEmpty() && options.get(0).isDisplayed();
        } catch (WebDriverException e) {
            return false;
        }
    }
}