package com.banking.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OpenAccountPage {

    private WebDriver driver;

    public OpenAccountPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By openAccountLink = By.linkText("Open New Account");
    private By accountTypeDropdown = By.id("type");
    private By openAccountButton = By.xpath("//input[@value='Open New Account']");

    // Actions
    public void openNewAccount() {

        driver.findElement(openAccountLink).click();
        driver.findElement(accountTypeDropdown).sendKeys("SAVINGS");
        driver.findElement(openAccountButton).click();

    }
}