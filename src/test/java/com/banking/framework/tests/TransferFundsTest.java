package com.banking.framework.tests;

import com.banking.framework.base.BaseTest;
import com.banking.framework.pages.LoginPage;
import com.banking.framework.pages.TransferFundsPage;
import org.junit.jupiter.api.Test;

public class TransferFundsTest extends BaseTest {

    @Test
    public void testTransferFunds() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        TransferFundsPage transferPage = new TransferFundsPage(driver);
        transferPage.transferFunds("100");

    }
}