package com.banking.framework.tests;

import com.banking.framework.base.BaseTest;
import com.banking.framework.pages.LoginPage;
import com.banking.framework.utils.TestDataReader;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Test;

public class LoginTest extends BaseTest {

    @Test
    @Description("Verify user can login to ParaBank using valid credentials")
    public void testLogin() {

        LoginPage loginPage = new LoginPage(driver);

        String username = TestDataReader.getLoginUsername();
        String password = TestDataReader.getLoginPassword();

        performLogin(loginPage, username, password);
    }

    @Step("Login with username: {1}")
    public void performLogin(LoginPage loginPage, String username, String password) {

        loginPage.login(username, password);

    }
}