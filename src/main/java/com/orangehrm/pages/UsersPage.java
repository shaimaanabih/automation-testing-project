package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class UsersPage extends BasePage {

    private static final By ADD_BUTTON = By.xpath("//button[contains(.,'Add')]");

    @Step("Click 'Add'")
    public AddUserPage clickAdd() {
        click(ADD_BUTTON);
        return new AddUserPage().waitUntilOpened();
    }
}
