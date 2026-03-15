package com.banking.framework.base;

import com.banking.framework.drivers.DriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void setup() {

        driver = DriverManager.getDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");

    }

    @AfterEach
    public void tearDown() {

        DriverManager.quitDriver();

    }
}