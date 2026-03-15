package com.banking.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    private WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    private By registerLink = By.linkText("Register");
    private By firstName = By.id("customer.firstName");
    private By lastName = By.id("customer.lastName");
    private By address = By.id("customer.address.street");
    private By city = By.id("customer.address.city");
    private By state = By.id("customer.address.state");
    private By zipCode = By.id("customer.address.zipCode");
    private By phone = By.id("customer.phoneNumber");
    private By ssn = By.id("customer.ssn");
    private By username = By.id("customer.username");
    private By password = By.id("customer.password");
    private By confirmPassword = By.id("repeatedPassword");
    private By registerButton = By.xpath("//input[@value='Register']");

    // Actions
    public void openRegistrationPage() {
        driver.findElement(registerLink).click();
    }

    public void registerUser(String user) {

        openRegistrationPage();

        driver.findElement(firstName).sendKeys("John");
        driver.findElement(lastName).sendKeys("Doe");
        driver.findElement(address).sendKeys("123 Main Street");
        driver.findElement(city).sendKeys("New York");
        driver.findElement(state).sendKeys("NY");
        driver.findElement(zipCode).sendKeys("10001");
        driver.findElement(phone).sendKeys("9999999999");
        driver.findElement(ssn).sendKeys("12345");

        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys("password123");
        driver.findElement(confirmPassword).sendKeys("password123");

        driver.findElement(registerButton).click();
    }
}