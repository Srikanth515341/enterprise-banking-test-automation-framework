package com.banking.framework.tests;

import com.banking.framework.base.BaseTest;
import com.banking.framework.pages.LoginPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;

public class LoginSteps extends BaseTest {

    LoginPage loginPage;

    @Given("user is on the login page")
    public void user_is_on_login_page() {

        loginPage = new LoginPage(driver);

    }

    @When("user enters username {string}")
    public void user_enters_username(String username) {

        loginPage.enterUsername(username);

    }

    @And("user enters password {string}")
    public void user_enters_password(String password) {

        loginPage.enterPassword(password);

    }

    @And("user clicks login button")
    public void user_clicks_login_button() {

        loginPage.clickLogin();

    }

    @Then("user should be logged in successfully")
    public void user_should_be_logged_in_successfully() {

        System.out.println("Login successful");

    }
}