package com.orangehrm.tests;

import com.orangehrm.pages.SidebarPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

@Epic("OrangeHRM")
@Feature("Sidebar")
public class SidebarTest extends BaseTest {

    private static final List<String> EXPECTED_MENU_ITEMS = List.of(
            "Admin", "PIM", "Leave", "Time", "Recruitment", "My Info", "Performance", "Dashboard", "Directory");

    @Test(description = "TC11 - Verify the sidebar menu UI")
    @Description("The sidebar contains all the expected menu items")
    public void verifySidebarMenu() {
        loginAsAdmin();
        SidebarPage sidebar = new SidebarPage();

        List<String> missing = EXPECTED_MENU_ITEMS.stream()
                .filter(item -> !sidebar.isMenuItemDisplayed(item))
                .toList();

        Assert.assertTrue(missing.isEmpty(), "These menu items are not displayed in the sidebar: " + missing);
    }
}
