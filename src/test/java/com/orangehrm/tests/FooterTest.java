package com.orangehrm.tests;

import com.orangehrm.pages.FooterPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("OrangeHRM")
@Feature("Footer")
public class FooterTest extends BaseTest {

    @Test(description = "TC10 - Verify the OrangeHRM footer/branding link")
    @Description("The footer shows 'OrangeHRM, Inc' and its link opens orangehrm.com in a new tab")
    public void verifyFooterBrandingLink() {
        loginAsAdmin();
        FooterPage footer = new FooterPage().scrollToFooter();

        Assert.assertTrue(footer.getFooterText().contains("OrangeHRM, Inc"),
                "Footer text should contain 'OrangeHRM, Inc' but was: " + footer.getFooterText());

        footer.clickOrangeHrmLink();
        String newTabUrl = footer.switchToNewTabAndGetUrl();

        Assert.assertTrue(newTabUrl.contains("orangehrm.com"),
                "The new tab URL should contain orangehrm.com but was: " + newTabUrl);
    }
}
