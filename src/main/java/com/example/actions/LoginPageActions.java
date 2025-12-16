package com.example.actions;

import com.example.helpers.HelperClass;
import com.example.locators.LoginPageLocators;
import org.openqa.selenium.support.PageFactory;

public class LoginPageActions {

    LoginPageLocators loginPageLocators = null;

    public LoginPageActions() {

        this.loginPageLocators = new LoginPageLocators();

        PageFactory.initElements(HelperClass.getDriver(),loginPageLocators);
    }

    public void login(String email, String password) {
        loginPageLocators.userName.sendKeys(email);
        loginPageLocators.passWord.sendKeys(password);
        loginPageLocators.loginButton.click();
    }

    // Get the error title of Login Page
    public String getErrorMessage() {

        return loginPageLocators.errorMessage.getText();
    }

    // LinkedIn Icon is displayed
    public Boolean getLinkedInIcon() {

        return loginPageLocators.linkedInIcon.isDisplayed();
    }

    // FaceBook Icon is displayed
    public Boolean getFaceBookIcon() {

        return loginPageLocators.faceBookIcon.isDisplayed();
    }

    public void clickOnForgetPasswordLink() {
        loginPageLocators.forgetPasswordLink.click();
    }

}
