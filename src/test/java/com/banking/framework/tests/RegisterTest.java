package com.banking.framework.tests;

import com.banking.framework.base.BaseTest;
import com.banking.framework.pages.RegisterPage;
import org.junit.jupiter.api.Test;

public class RegisterTest extends BaseTest {

    @Test
    public void testUserRegistration() {

        RegisterPage registerPage = new RegisterPage(driver);

        String username = "user" + System.currentTimeMillis();

        registerPage.registerUser(username);

    }
}