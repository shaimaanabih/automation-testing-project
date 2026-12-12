package com.orangehrm.dataproviders;

import com.orangehrm.utils.JsonDataReader;
import org.testng.annotations.DataProvider;

public class EmployeeDataProvider {

    @DataProvider(name = "existingEmployee")
    public static Object[][] existingEmployee() {
        return single("existingEmployee");
    }

    @DataProvider(name = "nonExistingEmployee")
    public static Object[][] nonExistingEmployee() {
        return single("nonExistingEmployee");
    }

    @DataProvider(name = "lastNameOnlyEmployee")
    public static Object[][] lastNameOnlyEmployee() {
        return single("lastNameOnlyEmployee");
    }

    @DataProvider(name = "newEmployee")
    public static Object[][] newEmployee() {
        return single("newEmployee");
    }

    private static Object[][] single(String section) {
        return new Object[][]{{JsonDataReader.getEmployee(section)}};
    }
}
