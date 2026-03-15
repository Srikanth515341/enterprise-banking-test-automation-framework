package com.banking.framework.tests;

import com.banking.framework.base.BaseTest;
import com.banking.framework.pages.LoginPage;
import com.banking.framework.pages.OpenAccountPage;
import org.junit.jupiter.api.Test;

public class OpenAccountTest extends BaseTest {

    @Test
    public void testOpenNewAccount() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        OpenAccountPage accountPage = new OpenAccountPage(driver);
        accountPage.openNewAccount();

    }
}