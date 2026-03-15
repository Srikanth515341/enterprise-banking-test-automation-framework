package com.banking.framework.tests;

import com.banking.framework.base.BaseTest;
import com.banking.framework.pages.BillPayPage;
import com.banking.framework.pages.LoginPage;
import org.junit.jupiter.api.Test;

public class BillPayTest extends BaseTest {

    @Test
    public void testBillPayment() {

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("john", "demo");

        BillPayPage billPayPage = new BillPayPage(driver);
        billPayPage.payBill();
    }
}