package com.orangehrm.dataproviders;

import com.orangehrm.models.LoginData;
import com.orangehrm.utils.JsonDataReader;
import org.testng.annotations.DataProvider;

import java.util.List;

public class LoginDataProvider {

    @DataProvider(name = "validLogin")
    public static Object[][] validLogin() {
        return new Object[][]{{JsonDataReader.getValidLogin()}};
    }

    @DataProvider(name = "invalidLogins")
    public static Object[][] invalidLogins() {
        List<LoginData> rows = JsonDataReader.getInvalidLogins();
        Object[][] data = new Object[rows.size()][1];
        for (int i = 0; i < rows.size(); i++) {
            data[i][0] = rows.get(i);
        }
        return data;
    }
}
