package com.banking.framework.tests;

import com.banking.framework.base.BaseTest;
import com.banking.framework.pages.AccountOverviewPage;
import com.banking.framework.pages.LoginPage;
import org.junit.jupiter.api.Test;

public class AccountOverviewTest extends BaseTest {

    @Test
    public void testAccountOverview() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        AccountOverviewPage accountOverviewPage = new AccountOverviewPage(driver);
        accountOverviewPage.openAccountsOverview();
    }
}