package com.banking.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TransferFundsPage {

    private WebDriver driver;

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By transferFundsLink = By.linkText("Transfer Funds");
    private By amountField = By.id("amount");
    private By transferButton = By.xpath("//input[@value='Transfer']");

    // Actions
    public void transferFunds(String amount) {

        driver.findElement(transferFundsLink).click();
        driver.findElement(amountField).sendKeys(amount);
        driver.findElement(transferButton).click();

    }
}