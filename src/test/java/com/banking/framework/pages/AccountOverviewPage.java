package com.banking.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountOverviewPage {

    private WebDriver driver;

    public AccountOverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By accountOverviewLink = By.linkText("Accounts Overview");

    public void openAccountsOverview() {
        driver.findElement(accountOverviewLink).click();
    }
}