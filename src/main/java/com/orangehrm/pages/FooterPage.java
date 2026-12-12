package com.orangehrm.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class FooterPage extends BasePage {

    private static final By ORANGEHRM_LINK = By.xpath("//a[contains(text(),'OrangeHRM, Inc')]");

    private String originalWindow;

    @Step("Scroll down to the footer")
    public FooterPage scrollToFooter() {
        scrollIntoView(ORANGEHRM_LINK);
        return this;
    }

    @Step("Read the footer link text")
    public String getFooterText() {
        return getText(ORANGEHRM_LINK);
    }

    @Step("Click the 'OrangeHRM, Inc' link")
    public void clickOrangeHrmLink() {
        originalWindow = driver.getWindowHandle();
        click(ORANGEHRM_LINK);
    }

    @Step("Switch to the new tab and read its URL")
    public String switchToNewTabAndGetUrl() {
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }
        wait.until(d -> !d.getCurrentUrl().equals("about:blank"));
        return driver.getCurrentUrl();
    }
}
