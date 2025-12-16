package com.example.definitions;

import com.example.actions.ForgotPasswordActions;
import com.example.actions.HomePageActions;
import com.example.actions.LoginPageActions;
import com.example.helpers.HelperClass;
import io.cucumber.java.en.*;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;


public class LoginPageDefinitions {

    LoginPageActions objLogin = new LoginPageActions();
    HomePageActions objHomePage = new HomePageActions();
    ForgotPasswordActions objForgetPassword = new ForgotPasswordActions();


    @Given("User is on HRMLogin page {string}")
    public void openLoginPage(String url) {
        HelperClass.openPage(url);

    }

    @When("User enters username as {string} and password as {string}")
    public void goToHomePage(String email, String password) {
        objLogin.login(email,password);

    }

    @When(("User clicks on Forgot your Password Link"))
    public void goToForgotYourPasswordPage() {
        objLogin.clickOnForgetPasswordLink();
    }




    @Then("User should be able to login sucessfully and new page open")
    public void verifyLogin() {

        // Verify Account page
        Assertions.assertTrue(objHomePage.getHomePageText().contains("Dashboard"));

    }

    @Then("User should be able to see error message {string}")
    public void verifyErrorMessage(String expectedErrorMessage) {

        // Verify home page
        Assertions.assertEquals(objLogin.getErrorMessage(),expectedErrorMessage);

    }

    @Then("User should be able to see LinkedIn Icon")
    public void verifyLinkedInIcon( ) {

        Assertions.assertTrue(objLogin.getLinkedInIcon());
    }

    @Then("User should be able to see FaceBook Icon")
    public void verifyFaceBookIcon( ) {

        Assertions.assertTrue(objLogin.getFaceBookIcon());
    }

    @Then("User should navigate to a new page")
    public void verfiyForgetYourPasswordPage() {
         Assertions.assertEquals(objForgetPassword.getForgetPasswordPageText(),"Reset Password");
    }
}
