package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LoginPage extends BasePage {

    private static final By USERNAME_INPUT = By.name("username");
    private static final By PASSWORD_INPUT = By.name("password");
    private static final By LOGIN_BUTTON = By.cssSelector("button[type='submit']");
    private static final By ERROR_ALERT = By.cssSelector("p.oxd-alert-content-text");
    private static final By FIELD_ERRORS = By.cssSelector("span.oxd-input-field-error-message");

    @Step("Log in with username '{0}'")
    public void login(String username, String password) {
        type(USERNAME_INPUT, username);
        type(PASSWORD_INPUT, password);
        click(LOGIN_BUTTON);
    }

    @Step("Read the alert message shown above the form")
    public String getAlertMessage() {
        return getText(ERROR_ALERT);
    }

    /** Waits for the validation messages under both fields and returns their texts, top to bottom. */
    @Step("Read the validation messages under the fields")
    public List<String> getFieldErrorMessages() {
        wait.until(d -> d.findElements(FIELD_ERRORS).size() >= 2);
        return driver.findElements(FIELD_ERRORS).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .toList();
    }
}
