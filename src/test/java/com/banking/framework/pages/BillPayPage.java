package com.banking.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BillPayPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public BillPayPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators
    private By billPayLink = By.linkText("Bill Pay");
    private By payeeName = By.name("payee.name");
    private By address = By.name("payee.address.street");
    private By city = By.name("payee.address.city");
    private By state = By.name("payee.address.state");
    private By zipCode = By.name("payee.address.zipCode");
    private By phone = By.name("payee.phoneNumber");
    private By account = By.name("payee.accountNumber");
    private By verifyAccount = By.name("verifyAccount");
    private By amount = By.name("amount");
    private By sendPaymentButton = By.xpath("//input[@value='Send Payment']");

    public void payBill() {

        WebElement billPayElement = wait.until(ExpectedConditions.elementToBeClickable(billPayLink));
        billPayElement.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(payeeName)).sendKeys("Electric Company");
        driver.findElement(address).sendKeys("123 Street");
        driver.findElement(city).sendKeys("New York");
        driver.findElement(state).sendKeys("NY");
        driver.findElement(zipCode).sendKeys("10001");
        driver.findElement(phone).sendKeys("9999999999");
        driver.findElement(account).sendKeys("12345");
        driver.findElement(verifyAccount).sendKeys("12345");
        driver.findElement(amount).sendKeys("50");

        wait.until(ExpectedConditions.elementToBeClickable(sendPaymentButton)).click();
    }
}