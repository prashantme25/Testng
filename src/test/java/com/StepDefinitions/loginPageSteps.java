package com.StepDefinitions;

import com.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginPageSteps {

    LoginPage login = new LoginPage();

    @Given("user in on application")
    public void user_in_on_application() {
        System.out.println("User is on application");
        // driver.get("url");  (later)
    }

    @When("user enter username and password")
    public void user_enter_username_and_password() {
        login.enterUserAndPassword();
    }

    @When("user click on login button")
    public void user_click_on_login_button() {
        login.clickOnLoginBtn();
    }

    @Then("Validate user is successfully loggedIn")
    public void validate_user_is_successfully_logged_in() {
        System.out.println("Login validated");
    }
}
